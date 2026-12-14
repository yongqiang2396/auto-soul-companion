package com.yongqiang.soulcompanion.presentation.ui.settings

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardOptions
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yongqiang.soulcompanion.domain.model.RoleProfile
import com.yongqiang.soulcompanion.presentation.theme.SoulCompanionTheme
import com.yongqiang.soulcompanion.util.Extensions.ifBlank
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.scoped
import kotlinx.coroutines.launch
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.PowerSettingsNew
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel = viewModel(),
    onBackClick: () -> Unit
) {
    val context = LocalContext.current
    val config by viewModel.config.collectAsStateWithLifecycle()
    val roleProfile by viewModel.roleProfile.collectAsStateWithLifecycle()
    val isSaving by viewModel.isSaving.collectAsStateWithLifecycle()
    val saveResult by viewModel.saveResult.collectAsStateWithLifecycle()

    val colors = SoulCompanionTheme.colorScheme

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Top
    ) {
        // Top App Bar
        TopAppBar(
            modifier = Modifier.fillMaxWidth(),
            navigationIcon = {
                IconButton(onClick = onBackClick) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBack,
                        contentDescription = "返回",
                        tint = colors.onSurface
                    )
                }
            },
            title = {
                Text(text = "设置", fontSize = 20.sp, color = colors.onSurface)
            },
            actions = {
                Button(
                    onClick = { viewModel.save() },
                    enabled = !isSaving,
                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                        containerColor = colors.primary,
                        contentColor = colors.onPrimary
                    )
                ) {
                    if (isSaving) {
                        androidx.compose.material3.CircularProgressIndicator(
                            color = colors.onPrimary,
                            modifier = Modifier.size(20.dp)
                        )
                    } else {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Save, contentDescription = "")
                            androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(8.dp))
                            Text(text = "保存")
                        }
                    }
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = colors.surface,
                titleContentColor = colors.onSurface
            )
        )

        // Settings Content
        androidx.compose.foundation.layout.Box(
            modifier = Modifier.fillMaxSize()
        ) {
            androidx.compose.foundation.lazy.LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // API Settings Section
                SettingsSection(title = "API 设置", icon = Icons.Filled.Wifi) {
                    SettingItem(
                        title = "API 地址",
                        subtitle = "后端服务地址",
                        icon = Icons.Filled.Wifi
                    ) {
                        TextField(
                            value = config.apiEndpoint.ifBlank(""),
                            onValueChange = { viewModel.updateApiEndpoint(it) },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                            colors = TextFieldDefaults.textFieldColors(
                                containerColor = colors.surfaceVariant
                            )
                        )
                    }

                    SettingItem(
                        title = "API Key",
                        subtitle = "认证密钥（可选）",
                        icon = Icons.Filled.Security
                    ) {
                        TextField(
                            value = config.apiKey.ifBlank(""),
                            onValueChange = { viewModel.updateApiKey(it) },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                            visualTransformation = androidx.compose.ui.text.input.PasswordVisualTransformation(),
                            colors = TextFieldDefaults.textFieldColors(
                                containerColor = colors.surfaceVariant
                            )
                        )
                    }
                }

                Divider()

                // Role Settings Section
                SettingsSection(title = "角色设置", icon = Icons.Filled.Psychology) {
                    SettingItem(
                        title = "角色名称",
                        subtitle = "AI 伴侣的名字",
                        icon = Icons.Filled.Psychology
                    ) {
                        TextField(
                            value = roleProfile.name.ifBlank(""),
                            onValueChange = { viewModel.updateRoleName(it) },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            colors = TextFieldDefaults.textFieldColors(
                                containerColor = colors.surfaceVariant
                            )
                        )
                    }

                    SettingItem(
                        title = "角色性格",
                        subtitle = "选择 AI 的性格风格",
                        icon = Icons.Filled.Psychology
                    ) {
                        PersonalityDropdown(
                            selected = roleProfile.personality,
                            onSelect = { viewModel.updatePersonality(it) }
                        )
                    }

                    SettingItem(
                        title = "语言",
                        subtitle = "对话语言",
                        icon = Icons.Filled.Language
                    ) {
                        LanguageDropdown(
                            selected = roleProfile.language,
                            onSelect = { viewModel.updateLanguage(it) }
                        )
                    }
                }

                Divider()

                // Runtime Settings Section
                SettingsSection(title = "运行设置", icon = Icons.Filled.PowerSettingsNew) {
                    SettingItem(
                        title = "前台服务",
                        subtitle = "保持应用后台运行",
                        icon = Icons.Filled.PowerSettingsNew
                    ) {
                        Switch(
                            checked = config.foregroundService,
                            onCheckedChange = { viewModel.updateForegroundService(it) },
                            colors = androidx.compose.material3.SwitchDefaults.colors(
                                thumbColor = colors.primary,
                                trackColor = colors.primaryContainer
                            )
                        )
                    }

                    SettingItem(
                        title = "保持唤醒",
                        subtitle = "防止 CPU 休眠",
                        icon = Icons.Filled.Wifi
                    ) {
                        Switch(
                            checked = config.wakeLock,
                            onCheckedChange = { viewModel.updateWakeLock(it) },
                            colors = androidx.compose.material3.SwitchDefaults.colors(
                                thumbColor = colors.primary,
                                trackColor = colors.primaryContainer
                            )
                        )
                    }

                    SettingItem(
                        title = "开机自启",
                        subtitle = "设备启动时自动运行",
                        icon = Icons.Filled.PowerSettingsNew
                    ) {
                        Switch(
                            checked = config.autoStart,
                            onCheckedChange = { viewModel.updateAutoStart(it) },
                            colors = androidx.compose.material3.SwitchDefaults.colors(
                                thumbColor = colors.primary,
                                trackColor = colors.primaryContainer
                            )
                        )
                    }
                }

                Divider()

                // Data Settings Section
                SettingsSection(title = "数据设置", icon = Icons.Filled.Storage) {
                    SettingItem(
                        title = "数据同步",
                        subtitle = "同步记忆到云端",
                        icon = Icons.Filled.Sync
                    ) {
                        Switch(
                            checked = config.dataSync,
                            onCheckedChange = { viewModel.updateDataSync(it) },
                            colors = androidx.compose.material3.SwitchDefaults.colors(
                                thumbColor = colors.primary,
                                trackColor = colors.primaryContainer
                            )
                        )
                    }

                    SettingItem(
                        title = "备份",
                        subtitle = "自动备份本地数据",
                        icon = Icons.Filled.Storage
                    ) {
                        Switch(
                            checked = config.backupEnabled,
                            onCheckedChange = { viewModel.updateBackupEnabled(it) },
                            colors = androidx.compose.material3.SwitchDefaults.colors(
                                thumbColor = colors.primary,
                                trackColor = colors.primaryContainer
                            )
                        )
                    }

                    SettingItem(
                        title = "清空聊天记录",
                        subtitle = "删除所有本地对话记录",
                        icon = Icons.Filled.Refresh,
                        isDestructive = true
                    ) {
                        Button(
                            onClick = { /* TODO: show confirmation dialog */ },
                            colors = androidx.compose.material3.ButtonDefaults.outlinedButtonColors(
                                contentColor = colors.error,
                                outlinedBorderColor = colors.error
                            )
                        ) {
                            Text(text = "清空", color = colors.error)
                        }
                    }
                }

                Divider()

                // About Section
                SettingsSection(title = "关于", icon = Icons.Filled.Info) {
                    SettingItem(
                        title = "版本",
                        subtitle = "1.0.0",
                        icon = Icons.Filled.Info
                    ) {
                        Text(text = "1.0.0", color = colors.onSurfaceVariant)
                    }

                    SettingItem(
                        title = "开源协议",
                        subtitle = "MIT License",
                        icon = Icons.Filled.Info
                    ) {
                        Text(text = "MIT", color = colors.onSurfaceVariant)
                    }

                    SettingItem(
                        title = "隐私政策",
                        subtitle = "查看隐私政策",
                        icon = Icons.Filled.Info
                    ) {
                        Button(onClick = { /* TODO: open privacy policy */ }) {
                            Text(text = "查看")
                        }
                    }
                }
            }
        }

        // Save result toast/snackbar
        saveResult?.let { result ->
            androidx.compose.material3.SnackbarHost(androidx.compose.material3.SnackbarHostState()) { data ->
                androidx.compose.material3.Snackbar(
                    action = { /* dismiss */ },
                    dismissAction = { /* dismiss */ },
                    backgroundColor = if (result.contains("失败")) colors.errorContainer else colors.primaryContainer,
                    contentColor = if (result.contains("失败")) colors.onErrorContainer else colors.onPrimaryContainer
                ) {
                    Text(text = result)
                }
            }
        }
    }
}

@Composable
fun SettingsSection(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    content: @Composable () -> Unit
) {
    val colors = SoulCompanionTheme.colorScheme

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = "",
                tint = colors.primary,
                modifier = Modifier.size(20.dp)
            )
            androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = title,
                fontSize = 18.sp,
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                color = colors.onSurface
            )
        }
        content()
    }
}

@Composable
fun SettingItem(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    isDestructive: Boolean = false,
    trailing: @Composable () -> Unit
) {
    val colors = SoulCompanionTheme.colorScheme

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = colors.surfaceContainerLow
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = "",
                    tint = if (isDestructive) colors.error else colors.onSurfaceVariant,
                    modifier = Modifier.size(24.dp)
                )
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = title,
                        fontSize = 16.sp,
                        color = if (isDestructive) colors.error else colors.onSurface
                    )
                    Text(
                        text = subtitle,
                        fontSize = 12.sp,
                        color = colors.onSurfaceVariant
                    )
                }
            }
            trailing()
        }
    }
}

@Composable
fun PersonalityDropdown(
    selected: String,
    onSelect: (String) -> Unit
) {
    val colors = SoulCompanionTheme.colorScheme
    val options = RoleProfile.PERSONALITIES
    val displayNames = options.map { RoleProfile.getPersonalityDisplayName(it) }

    androidx.compose.material3.ExposedDropdownMenuBox(
        modifier = Modifier.fillMaxWidth()
    ) {
        TextField(
            value = RoleProfile.getPersonalityDisplayName(selected),
            onValueChange = {},
            readOnly = true,
            modifier = Modifier.fillMaxWidth(),
            label = { Text(text = "选择性格") },
            trailingIcon = {
                Icon(
                    imageVector = Icons.Default.ExpandMore,
                    contentDescription = "",
                    tint = colors.onSurfaceVariant
                )
            },
            colors = TextFieldDefaults.textFieldColors(
                containerColor = colors.surfaceVariant,
                focusedContainerColor = colors.surfaceVariant
            )
        )
        androidx.compose.material3.ExposedDropdownMenu(
            expanded = true, // controlled by parent state
            onDismissRequest = {}
        ) {
            options.forEachIndexed { index, option ->
                androidx.compose.material3.DropdownMenuItem(
                    text = { Text(text = displayNames[index]) },
                    onClick = { onSelect(option) }
                )
            }
        }
    }
}

@Composable
fun LanguageDropdown(
    selected: String,
    onSelect: (String) -> Unit
) {
    val colors = SoulCompanionTheme.colorScheme
    val options = RoleProfile.LANGUAGES
    val displayNames = options.map { RoleProfile.getLanguageDisplayName(it) }

    androidx.compose.material3.ExposedDropdownMenuBox(
        modifier = Modifier.fillMaxWidth()
    ) {
        TextField(
            value = RoleProfile.getLanguageDisplayName(selected),
            onValueChange = {},
            readOnly = true,
            modifier = Modifier.fillMaxWidth(),
            label = { Text(text = "选择语言") },
            trailingIcon = {
                Icon(
                    imageVector = Icons.Default.ExpandMore,
                    contentDescription = "",
                    tint = colors.onSurfaceVariant
                )
            },
            colors = TextFieldDefaults.textFieldColors(
                containerColor = colors.surfaceVariant,
                focusedContainerColor = colors.surfaceVariant
            )
        )
        androidx.compose.material3.ExposedDropdownMenu(
            expanded = true,
            onDismissRequest = {}
        ) {
            options.forEachIndexed { index, option ->
                androidx.compose.material3.DropdownMenuItem(
                    text = { Text(text = displayNames[index]) },
                    onClick = { onSelect(option) }
                )
            }
        }
    }
}