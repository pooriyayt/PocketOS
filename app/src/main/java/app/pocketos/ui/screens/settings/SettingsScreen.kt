package app.pocketos.ui.screens.settings

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.Icon
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import app.pocketos.core.media.LocalImageStore
import app.pocketos.ui.components.GradientCard
import app.pocketos.ui.components.ProfileAvatar
import app.pocketos.ui.design.ButtonStyle
import app.pocketos.ui.design.GlassBottomSheet
import app.pocketos.ui.design.GlassTextField
import app.pocketos.ui.design.HapticType
import app.pocketos.ui.design.LocalHaptics
import app.pocketos.ui.design.PocketButton
import kotlinx.coroutines.launch
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Storage
import androidx.compose.material.icons.rounded.Widgets
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.navigation.NavController
import app.pocketos.BuildConfig
import app.pocketos.R
import app.pocketos.data.prefs.AppLanguage
import app.pocketos.ui.LocalAppContainer
import app.pocketos.ui.components.BottomClearance
import app.pocketos.ui.navigation.Routes
import app.pocketos.ui.theme.LocalPocketColors
import app.pocketos.ui.theme.Spacing

@Composable
fun SettingsScreen(nav: NavController) {
    val container = LocalAppContainer.current
    val settings by container.settings.settings.collectAsState(initial = container.latestSettings)
    val c = LocalPocketColors.current
    var showProfileEditor by rememberSaveable { mutableStateOf(false) }

    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(horizontal = Spacing.gutter)) {
        item { Spacer(Modifier.statusBarsPadding().height(Spacing.lg)) }
        item {
            Row(Modifier.padding(top = Spacing.md), verticalAlignment = Alignment.CenterVertically) {
                app.pocketos.ui.design.GlassIconButton(
                    androidx.compose.material.icons.Icons.AutoMirrored.Rounded.ArrowBack,
                    stringResource(R.string.back),
                    { nav.popBackStack() },
                    level = app.pocketos.ui.design.GlassLevel.L1,
                )
                Spacer(Modifier.width(Spacing.sm))
                Text(
                    stringResource(R.string.nav_settings),
                    style = MaterialTheme.typography.headlineMedium,
                    color = c.textPrimary,
                    modifier = Modifier.semantics { heading() },
                )
            }
        }
        item {
            GradientCard(
                Modifier.fillMaxWidth().padding(top = Spacing.lg),
                onClick = { showProfileEditor = true },
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    ProfileAvatar(
                        photoPath = settings.profilePhotoPath,
                        displayName = settings.displayName,
                        size = 56.dp,
                        fallbackIcon = Icons.Rounded.Shield,
                        translucentWhite = true,
                    )
                    Spacer(Modifier.width(Spacing.lg))
                    Column(Modifier.weight(1f)) {
                        Text(
                            settings.displayName.ifBlank { stringResource(R.string.app_name) },
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.White,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            stringResource(R.string.tap_to_edit_profile),
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.85f),
                        )
                    }
                    Box(
                        Modifier.size(36.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.18f)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(Icons.Rounded.Edit, contentDescription = stringResource(R.string.edit_profile), tint = Color.White, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }
        item {
            Spacer(Modifier.height(Spacing.md))
            SettingsGroup {
                SettingsRow(
                    Icons.Rounded.Favorite,
                    stringResource(R.string.support_title),
                    stringResource(R.string.support_entry_sub),
                    tint = c.tones.pink,
                ) { nav.navigate(Routes.Support) }
            }
        }
        item {
            SettingsGroup(stringResource(R.string.settings_security)) {
                SettingsRow(
                    Icons.Rounded.Security,
                    stringResource(R.string.privacy_notice),
                    stringResource(R.string.privacy_first_tagline),
                ) { nav.navigate(Routes.PrivacyNotice) }
                SettingsRow(
                    Icons.Rounded.Lock,
                    stringResource(R.string.settings_security),
                    stringResource(if (settings.appLockEnabled) R.string.app_lock_on else R.string.app_lock_off),
                ) { nav.navigate(Routes.Security) }
                SettingsRow(
                    Icons.Rounded.Widgets,
                    stringResource(R.string.settings_widgets_privacy),
                    stringResource(R.string.settings_widgets_privacy_subtitle),
                ) { nav.navigate(Routes.Privacy) }
            }
        }
        item {
            SettingsGroup(stringResource(R.string.settings_appearance)) {
                SettingsRow(
                    Icons.Rounded.Palette,
                    stringResource(R.string.settings_appearance),
                    stringResource(R.string.settings_appearance_subtitle),
                ) { nav.navigate(Routes.Appearance) }
                SettingsRow(
                    Icons.Rounded.Language,
                    stringResource(R.string.settings_language),
                    stringResource(
                        when (settings.language) {
                            AppLanguage.SYSTEM -> R.string.language_system
                            AppLanguage.ENGLISH -> R.string.language_english
                            AppLanguage.PERSIAN -> R.string.language_persian
                        }
                    ),
                ) { nav.navigate(Routes.Appearance) }
                SettingsRow(
                    Icons.Rounded.Notifications,
                    stringResource(R.string.settings_notifications),
                    stringResource(R.string.settings_notifications_subtitle),
                ) { nav.navigate(Routes.Notifications) }
            }
        }
        item {
            SettingsGroup(stringResource(R.string.settings_backup_title)) {
                SettingsRow(
                    Icons.Rounded.Storage,
                    stringResource(R.string.settings_export_delete),
                    stringResource(R.string.settings_export_delete_subtitle),
                ) { nav.navigate(Routes.Data) }
            }
        }
        item {
            SettingsGroup(stringResource(R.string.settings_about_group)) {
                SettingsRow(
                    Icons.Rounded.Info,
                    stringResource(R.string.about_pocketos),
                    stringResource(R.string.version_value, BuildConfig.VERSION_NAME),
                ) { nav.navigate(Routes.About) }
            }
        }
        item { BottomClearance() }
    }

    if (showProfileEditor) {
        ProfileEditorSheet(
            initialName = settings.displayName,
            initialPhotoPath = settings.profilePhotoPath,
            onDismiss = { showProfileEditor = false },
        )
    }
}

@Composable
private fun ProfileEditorSheet(
    initialName: String,
    initialPhotoPath: String,
    onDismiss: () -> Unit,
) {
    val container = LocalAppContainer.current
    val context = LocalContext.current
    val haptics = LocalHaptics.current
    val c = LocalPocketColors.current
    val scope = rememberCoroutineScope()

    var name by rememberSaveable { mutableStateOf(initialName) }
    var photoPath by rememberSaveable { mutableStateOf(initialPhotoPath) }

    val picker = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        if (uri != null) {
            scope.launch {
                val saved = LocalImageStore.savePickedImage(context, uri, folder = "profile", maxDimensionPx = 512)
                if (saved != null) {
                    if (photoPath.isNotBlank() && photoPath != initialPhotoPath) {
                        LocalImageStore.deleteFile(context, photoPath)
                    }
                    photoPath = saved
                }
            }
        }
    }

    GlassBottomSheet(onDismiss = onDismiss, title = stringResource(R.string.edit_profile)) {
        Column(
            Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(
                Modifier
                    .size(96.dp)
                    .clickable {
                        container.appLock.allowExternalActivity()
                        picker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                    },
                contentAlignment = Alignment.BottomEnd,
            ) {
                ProfileAvatar(
                    photoPath = photoPath,
                    displayName = name,
                    size = 96.dp,
                )
                Box(
                    Modifier
                        .size(30.dp)
                        .clip(CircleShape)
                        .background(c.accent),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(Icons.Rounded.CameraAlt, contentDescription = stringResource(R.string.change_photo), tint = c.onAccent, modifier = Modifier.size(16.dp))
                }
            }
            Spacer(Modifier.height(Spacing.sm))
            Row(horizontalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                PocketButton(
                    stringResource(R.string.change_photo),
                    {
                        container.appLock.allowExternalActivity()
                        picker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                    },
                    style = ButtonStyle.Text,
                    icon = Icons.Rounded.CameraAlt,
                )
                if (photoPath.isNotBlank()) {
                    PocketButton(
                        stringResource(R.string.remove_photo),
                        {
                            if (photoPath != initialPhotoPath) {
                                LocalImageStore.deleteFile(context, photoPath)
                            }
                            photoPath = ""
                        },
                        style = ButtonStyle.Text,
                        icon = Icons.Rounded.DeleteOutline,
                    )
                }
            }
            Spacer(Modifier.height(Spacing.md))
            GlassTextField(
                value = name,
                onValueChange = { name = it.take(80) },
                label = stringResource(R.string.profile_name),
                placeholder = stringResource(R.string.profile_name_hint),
            )
            Spacer(Modifier.height(Spacing.xl))
            PocketButton(
                stringResource(R.string.save),
                {
                    scope.launch {
                        val trimmed = name.trim()
                        if (initialPhotoPath.isNotBlank() && initialPhotoPath != photoPath) {
                            LocalImageStore.deleteFile(context, initialPhotoPath)
                        }
                        container.settings.update {
                            it.copy(displayName = trimmed, profilePhotoPath = photoPath)
                        }
                        haptics.perform(HapticType.Success)
                        onDismiss()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                icon = Icons.Rounded.Check,
                haptic = HapticType.Confirm,
            )
        }
    }
}
