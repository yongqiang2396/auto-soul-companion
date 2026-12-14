package com.yongqiang.soulcompanion.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yongqiang.soulcompanion.domain.model.ChatMessage
import com.yongqiang.soulcompanion.presentation.theme.SoulCompanionTheme
import com.yongqiang.soulcompanion.util.Extensions.ifBlank

@Composable
fun MessageBubble(
    message: ChatMessage,
    modifier: Modifier = Modifier,
    onLongClick: (() -> Unit)? = null
) {
    val isUser = message.isFromUser
    val colors = SoulCompanionTheme.colorScheme

    val bubbleColor = if (isUser) colors.primary else colors.surfaceVariant
    val textColor = if (isUser) colors.onPrimary else colors.onSurfaceVariant
    val timeColor = if (isUser) colors.onPrimary.copy(alpha = 0.7f) else colors.onSurfaceVariant.copy(alpha = 0.7f)

    val bubbleShape = if (isUser) {
        RoundedCornerShape(topStart = 20.dp, topEnd = 4.dp, bottomStart = 20.dp, bottomEnd = 20.dp)
    } else {
        RoundedCornerShape(topStart = 4.dp, topEnd = 20.dp, bottomStart = 20.dp, bottomEnd = 20.dp)
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .combinedClickable(onLongClick = onLongClick) {},
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start,
        verticalAlignment = Alignment.Bottom
    ) {
        if (!isUser) {
            // Avatar for AI
            androidx.compose.foundation.layout.Box(
                modifier = Modifier.size(32.dp),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                Text(
                    text = "🤖",
                    fontSize = 20.sp
                )
            }
            androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(8.dp))
        }

        Column(
            modifier = Modifier
                .padding(vertical = 4.dp)
                .background(bubbleColor, shape = bubbleShape)
                .padding(horizontal = 16.dp, vertical = 10.dp)
                .widthIn(min = 60.dp, max = 280.dp),
            horizontalAlignment = if (isUser) Alignment.End else Alignment.Start
        ) {
            Text(
                text = message.content.ifBlank(""),
                color = textColor,
                fontSize = 16.sp,
                textAlign = if (isUser) TextAlign.End else TextAlign.Start
            )

            androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(top = 4.dp))

            Text(
                text = formatTime(message.timestamp),
                color = timeColor,
                fontSize = 10.sp,
                textAlign = if (isUser) TextAlign.End else TextAlign.Start
            )
        }

        if (isUser) {
            androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(8.dp))
            // User avatar
            androidx.compose.foundation.layout.Box(
                modifier = Modifier.size(32.dp),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                Text(
                    text = "👤",
                    fontSize = 20.sp
                )
            }
        }
    }
}

private fun formatTime(timestamp: Long): String {
    val calendar = java.util.Calendar.getInstance()
    calendar.timeInMillis = timestamp
    return java.text.SimpleDateFormat("HH:mm", java.util.Locale.getDefault()).format(calendar.time)
}