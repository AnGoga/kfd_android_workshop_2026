package ru.mephi.kfd_2026_android.presentation.common.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import ru.mephi.kfd_2026_android.core.Constants
import ru.mephi.kfd_2026_android.domain.model.News

@Composable
fun NewsCard(news: News, onClick: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().clickable(onClick = onClick)) {
        Column {
            news.imageUrl?.let { url ->
                AsyncImage(
                    model = "${Constants.BASE_URL}$url",
                    contentDescription = null,
                    modifier = Modifier.fillMaxWidth().height(180.dp),
                    contentScale = ContentScale.Crop
                )
            }
            Column(Modifier.padding(12.dp)) {
                Text(news.title, style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(4.dp))
                Text(
                    news.text.take(120) + if (news.text.length > 120) "..." else "",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(news.author.fullName, style = MaterialTheme.typography.labelMedium)
                    Spacer(Modifier.weight(1f))
                    Icon(Icons.Default.Favorite, null, Modifier.size(14.dp), tint = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.width(4.dp))
                    Text("${news.likesCount}", style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }
}
