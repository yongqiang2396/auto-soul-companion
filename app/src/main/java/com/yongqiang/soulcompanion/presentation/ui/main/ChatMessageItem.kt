package com.yongqiang.soulcompanion.presentation.ui.main

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yongqiang.soulcompanion.domain.model.ChatMessage
import com.yongqiang.soulcompanion.presentation.ui.components.MessageBubble
import com.yongqiang.soulcompanion.presentation.theme.SoulCompanionTheme

@Composable
fun ChatMessageItem(
    message: ChatMessage,
    modifier: Modifier = Modifier,
    onLongClick: (() -> Unit)? = null,
    onRetryClick: (() -> Unit)? = null
) {
    val isUser = message.isFromUser
    val colors = SoulCompanionTheme.colorScheme

    Column(
        modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 2.dp)
    ) {
        MessageBubble(
            message = message,
            onLongClick = onLongClick
        )

        // Show retry button for failed messages (if metadata contains error)
        val hasError = message.metadata["error"] == true
        if (!isUser && hasError && onRetryClick != null) {
            Row(
                modifier = Modifier.padding(top = 4.dp),
                horizontalArrangement = if (isUser) androidx.compose.foundation.layout.Arrangement.End else androidx.compose.foundation.layout.Arrangement.Start
            ) {
                if (!isUser) {
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(40.dp))
                }
                androidx.compose.material3.OutlinedButton(
                    onClick = onRetryClick,
                    modifier = Modifier.padding(horizontal = 8.dp),
                    colors = androidx.compose.material3.ButtonDefaults.outlinedButtonColors(
                        contentColor = colors.error,
                        outlinedBorderColor = colors.error
                    )
                ) {
                    Icon(
                        imageVector = androidx.compose.material.icons.Icons.Filled.Refresh,
                        contentDescription = "重试",
                        tint = colors.error
                    )
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "重试", fontSize = 12.sp)
                }
                if (isUser) {
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(40.dp))
                }
            }
        }
    }
}