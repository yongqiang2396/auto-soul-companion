package com.yongqiang.soulcompanion.presentation.ui.main

import android.os.Build
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardOptions
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yongqiang.soulcompanion.domain.model.ChatMessage
import com.yongqiang.soulcompanion.presentation.theme.SoulCompanionTheme
import com.yongqiang.soulcompanion.presentation.ui.components.SimpleTypingIndicator
import com.yongqiang.soulcompanion.util.Extensions.ifBlank
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.scoped
import kotlinx.coroutines.launch
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.CloudSync
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.material.icons.filled.Info
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.background
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.material3.IconButton
import androidx.compose.material.icons.filled.Close
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MainScreen(
    viewModel: MainViewModel = viewModel(),
    onSettingsClick: () -> Unit
) {
    val context = LocalContext.current
    val messages by viewModel.messages.collectAsStateWithLifecycle()
    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()
    val isTyping by viewModel.isTyping.collectAsStateWithLifecycle()
    val connectionStatus by viewModel.connectionStatus.collectAsStateWithLifecycle()
    val errorMessage by viewModel.errorMessage.collectAsStateWithLifecycle()
    val roleProfile by viewModel.roleProfile.collectAsStateWithLifecycle()

    var inputText by remember { mutableStateOf("") }
    val focusRequester = remember { FocusRequester() }

    val colors = SoulCompanionTheme.colorScheme

    val scrollState = rememberLazyListState()

    // Auto-scroll to bottom when new messages arrive
    androidx.compose.runtime.LaunchedEffect(messages.size) {
        scrollState.animateScrollToItem(messages.size - 1)
    }

    // Show error dialog
    errorMessage?.let { error ->
        ErrorDialog(message = error, onDismiss = { viewModel._errorMessage.value = null })
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Top
    ) {
        // Top App Bar
        TopAppBar(
            modifier = Modifier.fillMaxWidth(),
            title = {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // App icon
                    Box(
                        modifier = Modifier.size(32.dp),
                        contentAlignment = androidx.compose.ui.Alignment.Center
                    ) {
                        Text(text = "🤖", fontSize = 20.sp)
                    }
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = roleProfile.name.ifBlank("Soul Companion"),
                            fontSize = 18.sp,
                            color = colors.onSurface
                        )
                        Text(
                            text = when (connectionStatus) {
                                MainViewModel.ConnectionStatus.Connected -> "已连接"
                                MainViewModel.ConnectionStatus.Disconnected -> "未连接"
                                else -> "连接中..."
                            },
                            fontSize = 12.sp,
                            color = when (connectionStatus) {
                                MainViewModel.ConnectionStatus.Connected -> colors.primary
                                MainViewModel.ConnectionStatus.Disconnected -> colors.error
                                else -> colors.onSurfaceVariant
                            }
                        )
                    }
                }
            },
            actions = {
                IconButton(onClick = { viewModel.syncMemories() }) {
                    Icon(
                        imageVector = Icons.Filled.CloudSync,
                        contentDescription = "同步记忆",
                        tint = colors.onSurfaceVariant
                    )
                }
                IconButton(onClick = onSettingsClick) {
                    Icon(
                        imageVector = Icons.Filled.Settings,
                        contentDescription = "设置",
                        tint = colors.onSurfaceVariant
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = colors.surface,
                titleContentColor = colors.onSurface
            )
        )

        // Messages List
        androidx.compose.foundation.layout.Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 16.dp)
        ) {
            LazyColumn(
                state = scrollState,
                modifier = Modifier.fillMaxSize(),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
                reverseLayout = false
            ) {
                items(messages) { message ->
                    ChatMessageItem(
                        message = message,
                        onLongClick = { /* TODO: show context menu */ },
                        onRetryClick = { viewModel.retryLastMessage() }
                    )
                }
            }

            // Typing indicator
            if (isTyping) {
                SimpleTypingIndicator(isVisible = true)
            }

            // Loading overlay
            if (isLoading && messages.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    androidx.compose.material3.CircularProgressIndicator(
                        color = colors.primary
                    )
                }
            }
        }

        // Input Area
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(colors.surface)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                androidx.compose.material3.TextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .weight(1f),
                    placeholder = { Text(text = "输入消息…", color = colors.onSurfaceVariant) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                    keyboardActions = androidx.compose.ui.text.input.KeyboardActions(
                        onDone = { sendMessage() }
                    ),
                    colors = TextFieldDefaults.textFieldColors(
                        containerColor = colors.surfaceVariant,
                        focusedContainerColor = colors.surfaceVariant,
                        unfocusedContainerColor = colors.surfaceVariant
                    ),
                    shape = RoundedCornerShape(24.dp),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.Info,
                            contentDescription = "",
                            tint = colors.onSurfaceVariant.copy(alpha = 0.5f)
                        )
                    },
                    trailingIcon = {
                        if (inputText.isNotBlank()) {
                            IconButton(onClick = { sendMessage() }) {
                                Icon(
                                    imageVector = Icons.Filled.Send,
                                    contentDescription = "发送",
                                    tint = colors.primary
                                )
                            }
                        }
                    },
                    interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() }
                ) {
                    // Empty for text field
                }
            }
        }
    }

    fun sendMessage() {
        val text = inputText.trim()
        if (text.isNotEmpty() && !isLoading) {
            viewModel.sendMessage(text)
            inputText = ""
        }
    }
}

@Composable
fun ErrorDialog(
    message: String,
    onDismiss: () -> Unit
) {
    val colors = SoulCompanionTheme.colorScheme

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        androidx.compose.material3.Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
                .background(colors.surfaceContainerHigh)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "错误",
                    fontSize = 20.sp,
                    color = colors.error,
                    style = androidx.compose.material3.Typography.titleLarge
                )
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(top = 8.dp))
                Text(
                    text = message,
                    fontSize = 16.sp,
                    color = colors.onSurface,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(top = 24.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    Button(onClick = onDismiss) {
                        Text(text = "确定")
                    }
                }
            }
        }
    }
}