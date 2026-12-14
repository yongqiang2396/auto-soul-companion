package com.yongqiang.soulcompanion.presentation.ui.components

import androidx.compose.animation.animateFloatAsState
import androidx.compose.animation.core.animate
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yongqiang.soulcompanion.presentation.theme.SoulCompanionTheme
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.ReceiveChannel

@Composable
fun TypingIndicator(
    modifier: Modifier = Modifier,
    text: String = "正在输入…",
    isVisible: Boolean = true
) {
    if (!isVisible) return

    val colors = SoulCompanionTheme.colorScheme

    // Three bouncing dots animation
    val dot1Anim = animateFloatAsState(
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = keyframes {
                durationMillis = 600
                0f at 0
                1f at 200
                0f at 400
            },
            repeatMode = androidx.compose.animation.core.RepeatMode.Restart
        )
    )
    val dot2Anim = animateFloatAsState(
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = keyframes {
                durationMillis = 600
                0f at 150
                1f at 350
                0f at 550
            },
            repeatMode = androidx.compose.animation.core.RepeatMode.Restart
        )
    )
    val dot3Anim = animateFloatAsState(
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = keyframes {
                durationMillis = 600
                0f at 300
                1f at 500
                0f at 700
            },
            repeatMode = androidx.compose.animation.core.RepeatMode.Restart
        )
    )

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.Bottom
    ) {
        // AI Avatar
        Box(
            modifier = Modifier.size(32.dp),
            contentAlignment = androidx.compose.ui.Alignment.Center
        ) {
            Text(text = "🤖", fontSize = 20.sp)
        }
        androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(8.dp))

        Column(
            modifier = Modifier
                .padding(vertical = 4.dp)
                .background(colors.surfaceVariant, shape = androidx.compose.foundation.shape.RoundedCornerShape(topStart = 4.dp, topEnd = 20.dp, bottomStart = 20.dp, bottomEnd = 20.dp))
                .padding(horizontal = 16.dp, vertical = 10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Animated dots
                Dot(scale = dot1Anim.value, color = colors.onSurfaceVariant.copy(alpha = 0.6f))
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(4.dp))
                Dot(scale = dot2Anim.value, color = colors.onSurfaceVariant.copy(alpha = 0.6f))
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(4.dp))
                Dot(scale = dot3Anim.value, color = colors.onSurfaceVariant.copy(alpha = 0.6f))
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = text,
                    color = colors.onSurfaceVariant.copy(alpha = 0.7f),
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
private fun Dot(scale: Float, color: Color) {
    Box(
        modifier = Modifier
            .graphicsLayer { this.scaleX = scale; this.scaleY = scale }
            .size(8.dp)
            .background(color, CircleShape)
    )
}

// Alternative: Simple text-based typing indicator
@Composable
fun SimpleTypingIndicator(
    modifier: Modifier = Modifier,
    text: String = "正在输入…",
    isVisible: Boolean = true
) {
    if (!isVisible) return

    val colors = SoulCompanionTheme.colorScheme

    val animText by animate(
        target = text,
        animationSpec = infiniteRepeatable(
            animation = keyframes {
                durationMillis = 1200
                text at 0
                "${text}." at 300
                "${text}.." at 600
                "${text}..." at 900
            },
            repeatMode = androidx.compose.animation.core.RepeatMode.Restart
        ),
        label = "typingText"
    )

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.Bottom
    ) {
        Box(
            modifier = Modifier.size(32.dp),
            contentAlignment = androidx.compose.ui.Alignment.Center
        ) {
            Text(text = "🤖", fontSize = 20.sp)
        }
        androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(8.dp))

        Text(
            text = animText,
            color = colors.onSurfaceVariant.copy(alpha = 0.7f),
            fontSize = 14.sp,
            modifier = Modifier
                .padding(vertical = 10.dp, horizontal = 16.dp)
                .background(colors.surfaceVariant, shape = androidx.compose.foundation.shape.RoundedCornerShape(topStart = 4.dp, topEnd = 20.dp, bottomStart = 20.dp, bottomEnd = 20.dp))
        )
    }
}