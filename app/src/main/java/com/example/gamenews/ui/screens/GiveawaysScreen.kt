package com.example.gamenews.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.gamenews.R
import com.example.gamenews.model.Giveaway
import com.example.gamenews.model.orNullIfNotAvailable
import com.example.gamenews.ui.UiState
import com.example.gamenews.ui.components.CategoryLabel
import com.example.gamenews.ui.components.CenteredMessage
import com.example.gamenews.ui.components.StateContent

@Composable
fun GiveawaysScreen(uiState: UiState<List<Giveaway>>, onBack: () -> Unit, onRetry: () -> Unit) {
    Scaffold(
        topBar = { GameNewsTopBar(title = stringResource(R.string.free_games_title), onBack = onBack) },
    ) { innerPadding ->
        val modifier = Modifier.padding(innerPadding)
        StateContent(uiState, onRetry, modifier) { giveaways ->
            if (giveaways.isEmpty()) {
                CenteredMessage(stringResource(R.string.empty_giveaways), modifier)
            } else {
                LazyColumn(
                    modifier = modifier,
                    contentPadding = PaddingValues(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(giveaways, key = { it.id }) { GiveawayCard(it) }
                }
            }
        }
    }
}

@Composable
private fun GiveawayCard(giveaway: Giveaway) {
    val uriHandler = LocalUriHandler.current
    val secondaryColor = colorResource(R.color.secondary_text_gray)
    Card(modifier = Modifier.fillMaxWidth()) {
        Box(modifier = Modifier.fillMaxWidth().height(180.dp)) {
            AsyncImage(
                model = giveaway.image ?: giveaway.thumbnail,
                contentDescription = stringResource(R.string.giveaway_image_description),
                contentScale = ContentScale.Crop,
                placeholder = painterResource(R.drawable.ic_controller),
                error = painterResource(R.drawable.ic_controller),
                fallback = painterResource(R.drawable.ic_controller),
                modifier = Modifier.matchParentSize(),
            )
            giveaway.type?.let { CategoryLabel(it, Modifier.align(Alignment.TopStart).padding(8.dp)) }
        }
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(giveaway.title, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                giveaway.worth.orNullIfNotAvailable()?.let {
                    Text(it, color = secondaryColor, textDecoration = TextDecoration.LineThrough)
                }
                Text(
                    stringResource(R.string.giveaway_free),
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                )
            }
            giveaway.platforms?.let { Text(stringResource(R.string.giveaway_platforms, it), color = secondaryColor) }
            giveaway.description?.let { Text(it) }
            giveaway.instructions?.let {
                Text(stringResource(R.string.giveaway_instructions_title), fontWeight = FontWeight.Bold)
                Text(it.replace("\r\n", "\n"))
            }
            giveaway.publishedDate?.let {
                Text(stringResource(R.string.giveaway_published, it), color = secondaryColor, fontSize = 12.sp)
            }
            Text(
                giveaway.endDate.orNullIfNotAvailable()?.let { stringResource(R.string.giveaway_ends, it) }
                    ?: stringResource(R.string.giveaway_no_end_date),
                color = secondaryColor,
                fontSize = 12.sp,
            )
            giveaway.users?.let {
                Text(stringResource(R.string.giveaway_users, it), color = secondaryColor, fontSize = 12.sp)
            }
            giveaway.status?.let {
                Text(stringResource(R.string.giveaway_status, it), color = secondaryColor, fontSize = 12.sp)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                giveaway.openGiveawayUrl?.let { url ->
                    Button(onClick = { uriHandler.openUri(url) }) { Text(stringResource(R.string.claim_giveaway)) }
                }
                giveaway.gamerpowerUrl?.let { url ->
                    OutlinedButton(onClick = { uriHandler.openUri(url) }) {
                        Text(stringResource(R.string.open_gamerpower))
                    }
                }
            }
        }
    }
}
