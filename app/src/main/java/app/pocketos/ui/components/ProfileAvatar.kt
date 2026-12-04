package app.pocketos.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import app.pocketos.core.media.LocalImageStore
import app.pocketos.ui.theme.LocalPocketColors

@Composable
fun rememberLocalBitmap(path: String?): ImageBitmap? {
    val bitmap by produceState<ImageBitmap?>(initialValue = null, key1 = path) {
        value = LocalImageStore.loadBitmap(path)
    }
    return bitmap
}

fun initialsFromName(name: String): String =
    name.trim().split(" ").filter { it.isNotEmpty() }.take(2).joinToString("") { it.first().uppercase() }

@Composable
fun ProfileAvatar(
    photoPath: String,
    displayName: String,
    size: Dp,
    modifier: Modifier = Modifier,
    fallbackIcon: ImageVector = Icons.Rounded.Person,
    translucentWhite: Boolean = false,
) {
    val c = LocalPocketColors.current
    val bitmap = rememberLocalBitmap(photoPath)
    val initials = initialsFromName(displayName)
    val bgModifier = if (translucentWhite) {
        Modifier.background(Color.White.copy(alpha = 0.22f))
    } else {
        Modifier.background(c.brandGradient)
    }
    val fgColor = if (translucentWhite) Color.White else c.onAccent

    Box(
        modifier
            .size(size)
            .clip(CircleShape)
            .then(bgModifier),
        contentAlignment = Alignment.Center,
    ) {
        when {
            bitmap != null -> Image(
                bitmap = bitmap,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
            )
            initials.isNotEmpty() -> Text(
                text = initials,
                style = if (size >= 52.dp) MaterialTheme.typography.titleMedium else MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = fgColor,
            )
            else -> Icon(
                imageVector = fallbackIcon,
                contentDescription = null,
                tint = fgColor,
                modifier = Modifier.size(size * 0.48f),
            )
        }
    }
}
