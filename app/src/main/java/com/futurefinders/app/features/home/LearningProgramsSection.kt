package com.futurefinders.app.features.home

import androidx.annotation.DrawableRes
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ---------- Colours (same brand palette as the site) ----------
private val Navy = Color(0xFF0B3A8C)
private val Orange = Color(0xFFF58220)
private val SectionGray = Color(0xFFF0F0F0)
private val HeadingDark = Color(0xFF222222)
private val BodyDark = Color(0xFF333333)

// ---------- Content (copied from the website HTML) ----------
private data class ProgramPoint(val icon: ImageVector, val title: String, val text: String)

private val programPoints = listOf(
    ProgramPoint(
        Icons.Default.CheckCircle,
        "Global certification",
        "Certification that makes you to grab the best opportunities globally.",
    ),
    ProgramPoint(
        Icons.Default.Person,
        "Industry ready program",
        "We are not focusing to learn like a machine. We focus on thoughtful, innovative and creative learning.",
    ),
    ProgramPoint(
        Icons.Default.ThumbUp,
        "Job & self employment oriented",
        "Learning and education is considered as self-investment. This investment helps to work independently.",
    ),
    ProgramPoint(
        Icons.Default.Build,
        "Live projects",
        "Working and dealing with live projects helps to gain more experience. " +
            "Built-up more confidence and leads to achieve success as soon as possible.",
    ),
)

private const val SUPPORT_PHONE_LABEL = "+91 9855908009"
private const val SUPPORT_PHONE_URI = "tel:+919855908009"

// ---------- Section ----------
/**
 * @param image optional photo for the card, e.g. R.drawable.about_us_img.
 *              Null shows a plain placeholder block.
 */
@Composable
fun LearningProgramsSection(
    modifier: Modifier = Modifier,
    @DrawableRes image: Int? = null,
) {
    // The section is only composed once the LazyColumn scrolls it into view,
    // so flipping this on first composition plays the reveal at the right moment.
    var revealed by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { revealed = true }

    Column(
        modifier
            .fillMaxWidth()
            .background(SectionGray)
            .padding(horizontal = 24.dp, vertical = 40.dp),
    ) {
        // Orange line + small blue label
        Reveal(revealed, delayMs = 0) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier
                        .width(40.dp)
                        .height(2.dp)
                        .background(Orange),
                )
                Spacer(Modifier.width(12.dp))
                Text("INDUSTRY ORIENTED", color = Navy, fontSize = 14.sp, letterSpacing = 0.5.sp)
            }
        }
        Spacer(Modifier.height(10.dp))

        Reveal(revealed, delayMs = 100) {
            Text(
                "Learning & Career Programs",
                color = HeadingDark,
                fontSize = 30.sp,
                lineHeight = 36.sp,
                fontWeight = FontWeight.Bold,
            )
        }
        Spacer(Modifier.height(16.dp))

        Reveal(revealed, delayMs = 200) {
            Text(
                "We Have Dedicatedly Industry Ready Learning Program That Will Help You " +
                    "To Start Your Carrier In Innovative And Productive Sectors.",
                color = Color.Black,
                fontSize = 15.sp,
                lineHeight = 24.sp,
            )
        }
        Spacer(Modifier.height(28.dp))

        // Four feature points, one after another
        programPoints.forEachIndexed { index, point ->
            Reveal(revealed, delayMs = 300 + index * 120) {
                ProgramPointRow(point)
            }
            Spacer(Modifier.height(24.dp))
        }

        Spacer(Modifier.height(4.dp))
        Reveal(revealed, delayMs = 800) {
            SupportImageCard(image)
        }
    }
}

@Composable
private fun ProgramPointRow(point: ProgramPoint) {
    Row(verticalAlignment = Alignment.Top) {
        Icon(
            point.icon,
            contentDescription = null,
            tint = Orange,
            modifier = Modifier.size(40.dp),
        )
        Spacer(Modifier.width(16.dp))
        Column(Modifier.weight(1f)) {
            Text(point.title, color = HeadingDark, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(6.dp))
            Text(point.text, color = BodyDark, fontSize = 14.sp, lineHeight = 22.sp)
        }
    }
}

/** Photo with the white "Save Time, Save Opportunity!" card overlapping its bottom edge. */
@Composable
private fun SupportImageCard(@DrawableRes image: Int?) {
    val uriHandler = LocalUriHandler.current

    // bottom padding leaves room for the part of the card that hangs below the photo
    Box(
        Modifier
            .fillMaxWidth()
            .padding(bottom = 36.dp),
    ) {
        Box(
            Modifier
                .fillMaxWidth()
                .aspectRatio(1.25f)
                .background(Color(0xFFCFD8E3)),
        ) {
            if (image != null) {
                Image(
                    painter = painterResource(image),
                    contentDescription = "Support team member smiling at a laptop",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                )
            }
        }

        Row(
            Modifier
                .align(Alignment.BottomCenter)
                .padding(horizontal = 16.dp)
                .offset(y = 36.dp)
                .fillMaxWidth()
                .shadow(8.dp)
                .background(Color.White)
                .height(IntrinsicSize.Min),
        ) {
            // orange left edge, like the website
            Box(
                Modifier
                    .width(5.dp)
                    .fillMaxHeight()
                    .background(Orange),
            )
            Box(Modifier.weight(1f)) {
                // faint headset graphic behind the text
                Icon(
                    Icons.Default.Call,
                    contentDescription = null,
                    tint = Color.Black.copy(alpha = 0.06f),
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .padding(start = 12.dp)
                        .size(72.dp),
                )
                Column(Modifier.padding(horizontal = 20.dp, vertical = 18.dp)) {
                    Text(
                        "Save Time, Save Opportunity!",
                        color = HeadingDark,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        buildAnnotatedString {
                            append("Any query? Call ")
                            withStyle(SpanStyle(color = Navy, fontWeight = FontWeight.Bold)) {
                                append(SUPPORT_PHONE_LABEL)
                            }
                        },
                        color = BodyDark,
                        fontSize = 15.sp,
                        modifier = Modifier.clickable { uriHandler.openUri(SUPPORT_PHONE_URI) },
                    )
                }
            }
        }
    }
}

/** Fade + slide-up used for the staggered reveal. */
@Composable
private fun Reveal(visible: Boolean, delayMs: Int, content: @Composable () -> Unit) {
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(600, delayMillis = delayMs)) +
            slideInVertically(tween(600, delayMillis = delayMs, easing = FastOutSlowInEasing)) { it / 4 },
    ) {
        content()
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LearningProgramPrev(){
    LearningProgramsSection()
}
