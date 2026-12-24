package com.futurefinders.app.features.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text


import androidx.annotation.DrawableRes
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.futurefinders.app.R
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

// ---------- Brand colours (taken from the website) ----------
private val Navy = Color(0xFF0B3A8C)
private val NavyDark = Color(0xFF071F4D)
private val Orange = Color(0xFFF58220)
private val WhatsAppGreen = Color(0xFF25D366)
private val ScrollTopRed = Color(0xFFE8344A)

// ---------- Data ----------
private data class NavItem(val label: String, val icon: ImageVector)

private val navItems = listOf(
    NavItem("Home", Icons.Default.Home),
    NavItem("Services", Icons.Default.Build),
    NavItem("Courses", Icons.Default.List),
    NavItem("Contact Us", Icons.Default.Call),
    NavItem("Gallery", Icons.Default.Star),
    NavItem("Blog", Icons.Default.Edit),
    NavItem("Branch", Icons.Default.LocationOn),

)

private data class HeroSlide(
    val label: String,
    val headlineStart: String,
    val highlight: String,
    val headlineEnd: String,
    val subtitle: String,
    // Put your own drawables here, e.g. R.drawable.hero_code. Null = gradient only.
    @DrawableRes val image: Int? = null,
)

private val slides = listOf(
    HeroSlide("TECHNOLOGY & INNOVATION", "Transforming Ideas into ", "Digital Reality", "",
        "We turn innovative ideas into powerful technology solutions designed to help businesses grow, adapt, and succeed in the digital world."),
    HeroSlide("IT SOLUTIONS", "Smart Technology Solutions for a ", "Better Future", "",
        "From software development to modern digital solutions, we deliver reliable, scalable, and business-focused technology services."),
    HeroSlide("DIGITAL TRANSFORMATION", "Empowering Businesses ", "Through Technology", "",
        "We help businesses embrace digital transformation with modern solutions in AI, Cloud Computing, Data Analytics, Software Development, and Cybersecurity."),
    HeroSlide("CAREER & TRAINING", "Build Skills. Build Your Career. Build Your ", "Future.", "",
        "Get industry-focused training, practical experience, and career-oriented skills designed to prepare you for the rapidly changing technology industry."),
    HeroSlide("INDUSTRIAL TRAINING", "Industry-Ready Skills for the Next ", "Generation", "",
        "Our practical training programs connect learning with real-world projects, helping students and professionals develop the skills demanded by today's industries."),
    HeroSlide("FUTURE READY", "Your Future in ", "Technology Starts Here", "",
        "At Future Finders, we combine technology, innovation, training, and consultancy to create opportunities for businesses, students, and professionals."),
)

// ---------- Screen ----------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigate: (String) -> Unit = {},
    onFreeDemo: () -> Unit = {},
    onOnlineCourses: () -> Unit = {},
    onWhatsApp: () -> Unit = {},
    onLogout:()-> Unit
) {
    var whatsappPillVisibility by remember { mutableStateOf(true) }
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val listState = rememberLazyListState()
    var selected by remember { mutableStateOf("Home") }
    val showScrollTop by remember { derivedStateOf { listState.firstVisibleItemIndex > 0 } }
LaunchedEffect(true) {
while (true) {
    delay(3000.milliseconds)
    whatsappPillVisibility = !whatsappPillVisibility
}
}
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            AppDrawer(
                isOpen = drawerState.targetValue == DrawerValue.Open,
                selected = selected,
                onItemClick = { label ->
                    selected = label
                    onNavigate(label)
                    scope.launch { drawerState.close() }
                },
                onOnlineCourses = {
                    scope.launch { drawerState.close() }
                    onOnlineCourses()
                },
                onLogout = {
                    onLogout()
                }
            )
        },
    ) {
        Box(Modifier.fillMaxSize()) {
            LazyColumn(state = listState, modifier = Modifier
                .fillMaxSize()
                .background(Color.White),) {
                item {

                    Column {
                        TopBar(onMenu = { scope.launch { drawerState.open() } })
                        HeroSlider(onFreeDemo = onFreeDemo, onOnlineCourses = onOnlineCourses)
                    }
                }
                item {BrushHeading("Featured Courses")}
                item { CourseList() }
                item{LearningProgramsSection(image = R.drawable.about_us_img)}
                item{Spacer(Modifier.height(200.dp))}
            }

            // Floating WhatsApp pill (bottom-right, like the site)
            WhatsAppPill(
                pillVisibility = whatsappPillVisibility,
                onClick = onWhatsApp,
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 12.dp, bottom = 120.dp),
            )

            // Red scroll-to-top button, appears after scrolling
            AnimatedVisibility(
                visible = showScrollTop,
                enter = fadeIn() + slideInVertically { it },
                exit = fadeOut(),
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp),
            ) {
                Box(
                    Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(ScrollTopRed),
                    contentAlignment = Alignment.Center,
                ) {
                    IconButton(onClick = { scope.launch { listState.animateScrollToItem(0) } }) {
                        Icon(Icons.Default.KeyboardArrowUp, "Scroll to top", tint = Color.White)
                    }
                }
            }
        }
    }
}

// ---------- Top bar: only menu, logo, search (links now live in the drawer) ----------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TopBar(onMenu: () -> Unit) {
    TopAppBar(
        title = {
            Text(
                buildAnnotatedString {
                    withStyle(SpanStyle(color = Color.White, fontWeight = FontWeight.Bold)) {
                        append("Future ")
                    }
                    withStyle(SpanStyle(color = Orange, fontWeight = FontWeight.Bold)) {
                        append("Finders")
                    }
                },
                fontSize = 20.sp,
            )
        },
        navigationIcon = {
            IconButton(onClick = onMenu) {
                Icon(Icons.Default.Menu, contentDescription = "Open menu", tint = Color.White)
            }
        },
        actions = {
            IconButton(onClick = { /* TODO search */ }) {
                Icon(Icons.Default.Search, contentDescription = "Search", tint = Color.White)
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = Navy),
    )
}

// ---------- Side drawer ----------
@Composable
private fun AppDrawer(
    isOpen: Boolean,
    selected: String,
    onItemClick: (String) -> Unit,
    onOnlineCourses: () -> Unit,
    onLogout:()-> Unit
) {
    ModalDrawerSheet(drawerContainerColor = Color.White) {
        // Header
        Column(
            Modifier
                .fillMaxWidth()
                .background(Brush.verticalGradient(listOf(Navy, NavyDark)))
                .windowInsetsPadding(WindowInsets.statusBars)
                .padding(horizontal = 24.dp, vertical = 28.dp),
        ) {
            Text(
                buildAnnotatedString {
                    withStyle(SpanStyle(color = Color.White, fontWeight = FontWeight.Bold)) {
                        append("Future ")
                    }
                    withStyle(SpanStyle(color = Orange, fontWeight = FontWeight.Bold)) {
                        append("Finders")
                    }
                },
                fontSize = 26.sp,
            )
            Spacer(Modifier.height(4.dp))
            Text("Learn. Build. Grow.", color = Color.White.copy(alpha = 0.75f), fontSize = 13.sp)
        }

        Spacer(Modifier.height(12.dp))

        // Items slide in one after another each time the drawer opens
        navItems.forEachIndexed { index, item ->
            AnimatedVisibility(
                visible = isOpen,
                enter = fadeIn(tween(350, delayMillis = 80 + index * 60)) +
                        slideInHorizontally(
                            tween(350, delayMillis = 80 + index * 60, easing = FastOutSlowInEasing),
                        ) { -it / 2 },
                exit = fadeOut(tween(100)),
            ) {
                NavigationDrawerItem(
                    label = { Text(item.label, fontWeight = FontWeight.SemiBold) },
                    icon = { Icon(item.icon, contentDescription = null) },
                    selected = item.label == selected,
                    onClick = { onItemClick(item.label) },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding),
                    colors = NavigationDrawerItemDefaults.colors(
                        selectedContainerColor = Orange.copy(alpha = 0.12f),
                        selectedTextColor = Orange,
                        selectedIconColor = Orange,
                        unselectedTextColor = Navy,
                        unselectedIconColor = Navy,
                    ),
                )
            }
        }

        Spacer(Modifier.weight(1f))

        // "Online Courses" orange block from the website's nav bar
        Button(
            onClick = onOnlineCourses,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .height(48.dp),
            shape = RoundedCornerShape(4.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Orange),
        ) {
            Text("Online Courses", fontWeight = FontWeight.Bold)
        }
        Button(
            onClick = onLogout,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .height(48.dp),
            shape = RoundedCornerShape(4.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Orange),
        ) {
            Row(modifier=Modifier.padding(horizontal = 10.dp)) {
                Icon(Icons.Default.Logout, contentDescription = "Logout", tint = Color.White)
                Text("Logout", fontWeight = FontWeight.Bold)
            }

        }

    }
}

// ---------- Hero slider ----------
@Composable
private fun HeroSlider(onFreeDemo: () -> Unit, onOnlineCourses: () -> Unit) {
    val pagerState = rememberPagerState(pageCount = { slides.size })
    val scope = rememberCoroutineScope()

    // Auto-advance like the website carousel
    LaunchedEffect(pagerState) {
        while (true) {
            delay(6000.milliseconds)
            pagerState.animateScrollToPage(
                (pagerState.currentPage + 1) % slides.size,
                animationSpec = tween(700, easing = FastOutSlowInEasing),
            )
        }
    }

    Box(
        Modifier
            .fillMaxWidth()
            .height(520.dp),
    ) {
        HorizontalPager(state = pagerState, modifier = Modifier.fillMaxSize()) { page ->
            val slide = slides[page]
            val isActive = pagerState.settledPage == page

            Box(Modifier.fillMaxSize()) {
                // Background image + dark overlay
                if (slide.image != null) {
                    Image(
                        painter = painterResource(slide.image),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize(),
                    )
                } else {
                    Box(
                        Modifier
                            .fillMaxSize()
                            .background(
                                Brush.linearGradient(
                                    listOf(
                                        Color(0xFF0A1628),
                                        Color(0xFF16305C)
                                    )
                                )
                            ),
                    )
                }
                Box(
                    Modifier
                        .fillMaxSize()
                        .background(
                            Brush.horizontalGradient(
                                listOf(
                                    Color.Black.copy(alpha = 0.75f),
                                    Color.Black.copy(alpha = 0.35f)
                                ),
                            ),
                        ),
                )

                // Staggered content: label -> headline -> subtitle -> buttons
                Column(
                    Modifier
                        .fillMaxSize()
                        .padding(horizontal = 28.dp),
                    verticalArrangement = Arrangement.Center,
                ) {
                    StaggerIn(isActive, delayMs = 0) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                Modifier
                                    .width(36.dp)
                                    .height(1.dp)
                                    .background(Color.White),
                            )
                            Spacer(Modifier.width(10.dp))
                            Text(
                                slide.label,
                                color = Color.White,
                                fontSize = 12.sp,
                                letterSpacing = 1.sp,
                            )
                        }
                    }
                    Spacer(Modifier.height(14.dp))

                    StaggerIn(isActive, delayMs = 150) {
                        Text(
                            buildAnnotatedString {
                                append(slide.headlineStart)
                                withStyle(SpanStyle(color = Orange)) { append(slide.highlight) }
                                append(slide.headlineEnd)
                            },
                            color = Color.White,
                            fontSize = 32.sp,
                            lineHeight = 38.sp,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                    Spacer(Modifier.height(14.dp))

                    StaggerIn(isActive, delayMs = 300) {
                        Text(
                            slide.subtitle,
                            color = Color.White.copy(alpha = 0.9f),
                            fontSize = 14.sp,
                            lineHeight = 21.sp,
                        )
                    }
                    Spacer(Modifier.height(24.dp))

                    StaggerIn(isActive, delayMs = 500) {
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Button(
                                onClick = onFreeDemo,
                                shape = RoundedCornerShape(4.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Orange),
                            ) {
                                Icon(Icons.Default.PlayArrow, null, Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("FREE DEMO CLASS", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                            OutlinedButton(
                                onClick = onOnlineCourses,
                                shape = RoundedCornerShape(4.dp),
                                border = BorderStroke(1.dp, Color.White),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                            ) {
                                Icon(Icons.Default.Person, null, Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("ONLINE COURSES", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }

        // Prev / next arrows, like the website
        SliderArrow(
            icon = Icons.Default.KeyboardArrowLeft,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 16.dp, bottom = 16.dp),
        ) {
            scope.launch {
                pagerState.animateScrollToPage((pagerState.currentPage - 1 + slides.size) % slides.size)
            }
        }
        SliderArrow(
            icon = Icons.Default.KeyboardArrowRight,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 16.dp, bottom = 16.dp),
        ) {
            scope.launch {
                pagerState.animateScrollToPage((pagerState.currentPage + 1) % slides.size)
            }
        }
    }
}

/** Fade + slide-up, replayed every time the slide becomes active. */
@Composable
private fun StaggerIn(visible: Boolean, delayMs: Int, content: @Composable () -> Unit) {
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(600, delayMillis = delayMs)) +
                slideInVertically(tween(600, delayMillis = delayMs, easing = FastOutSlowInEasing)) { it / 3 },
        exit = fadeOut(tween(200)),
    ) {
        content()
    }
}

@Composable
private fun SliderArrow(icon: ImageVector, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(
        modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(Color.White.copy(alpha = 0.2f)),
        contentAlignment = Alignment.Center,
    ) {
        IconButton(onClick = onClick) {
            Icon(icon, contentDescription = null, tint = Color.White)
        }
    }
}

@Composable
private fun WhatsAppPill(onClick: () -> Unit, modifier: Modifier = Modifier, pillVisibility: Boolean) {
    AnimatedVisibility(
        visible = pillVisibility,
        modifier = modifier,
        enter = slideInHorizontally(
            animationSpec = tween(500, easing = FastOutSlowInEasing),
            initialOffsetX = { fullWidth -> fullWidth },
        ) + fadeIn(tween(500)),
        exit = slideOutHorizontally(
            animationSpec = tween(400, easing = FastOutSlowInEasing),
            targetOffsetX = { fullWidth -> fullWidth },
        ) + fadeOut(tween(400)),
    ) {
        Row(
            Modifier
                .clip(RoundedCornerShape(50))
                .background(WhatsAppGreen)
                .clickable(onClick = onClick)
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(Icons.Default.Call, null, tint = Color.White, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(6.dp))
            Text("How can I help you?", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Medium)
        }
    }
}
@Composable
private fun WhySection() {
    Column(
        Modifier
            .fillMaxWidth()
            .height(400.dp)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
    ) {
        Text("Why Future Finders?", color = Navy, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text(
            "Replace this placeholder with your Services / Courses sections.",
            color = Color.DarkGray,
        )
    }
}
@Composable
fun CourseCard( @DrawableRes image: Int ) {
    Card(
        modifier = Modifier
            .fillMaxWidth(0.5f)
            .padding(9.dp)

            .border(1.dp, NavyDark, shape = RoundedCornerShape(15))
           , // or appropriate height/aspect ratio
        shape = RoundedCornerShape(15),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp, pressedElevation = 15.dp
        )
    ) {
        Image(
            painterResource(image), contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(150.dp, 130.dp)
        )
    }
}
val courses = listOf(
    R.drawable.a,
    R.drawable.b,
    R.drawable.c,
    R.drawable.d,
    R.drawable.e,
    R.drawable.f,
    R.drawable.g,
    R.drawable.h
)
@Composable
fun CourseList() {
    val listState = rememberLazyListState()
    var lastInteractionTime by remember { mutableStateOf(0L) }

    LaunchedEffect(Unit) {

        while (true) {
            delay(2000.milliseconds)
            val timeSinceInteraction =System.currentTimeMillis() - lastInteractionTime
            if(!listState.isScrollInProgress&& timeSinceInteraction > 4000L) {

                if (courses.isNotEmpty()) {
                    var nextIndex=(listState.firstVisibleItemIndex+ 1) % courses.size
                  try{
                    listState.animateScrollToItem(nextIndex)
                }catch (e:Exception){

                }
                }
            }
        }
    }
    LazyRow(state = listState,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .scrollable(listState, Orientation.Horizontal)
            .pointerInput(Unit){
                awaitPointerEventScope {
                    while (true){
awaitPointerEvent()
                        lastInteractionTime=System.currentTimeMillis()
                    }
                }
            }
            ,
    ) {
        items(courses){index->
CourseCard(index)
        }
    }

}

@Composable
private fun BrushHeading(title: String, modifier: Modifier = Modifier) {
    Box(
        modifier
            .fillMaxWidth()
            .height(90.dp),
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = painterResource(R.drawable.brushstrokeimg),
            contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.fillMaxSize(),
        )
        Text(
            title,
            color = Color.Black,
            fontSize = 32.sp,
            fontWeight = FontWeight.Medium,
        )
    }
}

@Preview(showBackground = true,showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    //HomeScreen()
   LearningProgramsSection()
}