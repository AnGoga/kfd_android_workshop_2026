package ru.mephi.kfd_2026_android.presentation.screen.news.detail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import ru.mephi.kfd_2026_android.core.Constants

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewsDetailScreen(
    viewModel: NewsDetailViewModel,
    onBack: () -> Unit,
    onEditClick: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(uiState.news?.title ?: "") },
                navigationIcon = {
                    IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) }
                },
                actions = {
                    IconButton(onClick = onEditClick) { Icon(Icons.Default.Edit, null) }
                }
            )
        }
    ) { padding ->
        if (uiState.isLoading && uiState.news == null) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            return@Scaffold
        }

        val news = uiState.news ?: return@Scaffold

        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            item {
                news.imageUrl?.let {
                    AsyncImage(
                        model = "${Constants.BASE_URL}$it",
                        contentDescription = null,
                        modifier = Modifier.fillMaxWidth().height(220.dp),
                        contentScale = ContentScale.Crop
                    )
                }
                Column(Modifier.padding(16.dp)) {
                    Text(news.title, style = MaterialTheme.typography.headlineSmall)
                    Spacer(Modifier.height(4.dp))
                    Text("Автор: ${news.author.fullName}", style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.height(12.dp))
                    Text(news.text, style = MaterialTheme.typography.bodyLarge)
                    Spacer(Modifier.height(16.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { viewModel.toggleLike() }, enabled = !uiState.isLikeLoading) {
                            Icon(
                                if (uiState.likes.isNotEmpty()) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                null, tint = MaterialTheme.colorScheme.primary
                            )
                        }
                        Text("${news.likesCount} лайков")
                    }
                    if (uiState.likes.isNotEmpty()) {
                        Text(
                            uiState.likes.joinToString(", ") { it.fullName },
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(Modifier.height(16.dp))
                    HorizontalDivider()
                    Spacer(Modifier.height(8.dp))
                    Text("Комментарии", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        OutlinedTextField(
                            value = uiState.commentText,
                            onValueChange = { viewModel.onCommentTextChange(it) },
                            modifier = Modifier.weight(1f),
                            placeholder = { Text("Написать комментарий...") }
                        )
                        Spacer(Modifier.width(8.dp))
                        Button(
                            onClick = { viewModel.addComment() },
                            enabled = !uiState.isAddingComment && uiState.commentText.isNotBlank()
                        ) { Text("Отправить") }
                    }
                    Spacer(Modifier.height(8.dp))
                }
            }

            if (uiState.isCommentsLoading && uiState.comments.isEmpty()) {
                item {
                    Box(Modifier.fillMaxWidth().padding(16.dp), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(modifier = Modifier.size(24.dp))
                    }
                }
            }

            items(uiState.comments, key = { it.id }) { comment ->
                Column(Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
                    Text(comment.author.fullName, style = MaterialTheme.typography.labelMedium)
                    Text(comment.text, style = MaterialTheme.typography.bodyMedium)
                    HorizontalDivider(Modifier.padding(top = 6.dp))
                }
            }
        }
    }
}
