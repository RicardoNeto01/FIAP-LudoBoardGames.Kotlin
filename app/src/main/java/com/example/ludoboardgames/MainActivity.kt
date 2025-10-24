package com.example.ludoboardgames

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ludoboardgames.ui.components.GameSearchBar
import com.example.ludoboardgames.ui.theme.LudoBoardgamesTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import com.example.ludoboardgames.models.GamePublisher
import com.example.ludoboardgames.repository.getAllBoardGames
import com.example.ludoboardgames.repository.getAllGamesPublishers
import com.example.ludoboardgames.repository.getBoardGamesBy
import com.example.ludoboardgames.ui.components.BoardGameCardList
import com.example.ludoboardgames.ui.components.GamePublisherCard


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LudoBoardgamesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BoardGameScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun BoardGameScreen(modifier: Modifier = Modifier) {
    var searchTextState by remember {
        mutableStateOf("")
    }
    var gamesPublisherState by remember {
        mutableStateOf(getAllGamesPublishers())
    }
    var boardGamesListState by remember {
        mutableStateOf(getAllBoardGames()) }


    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Text(text = "BoardGames", fontSize = 24.sp, fontWeight = FontWeight.Bold)



        GameSearchBar(
            label = "Nome do jogo",
            searchText = searchTextState,
            onSearchTextChange = {
                searchTextState = it
            },
            onSearch = {
                boardGamesListState = getBoardGamesBy(it)
            },
            onClear = {
                searchTextState = ""
                boardGamesListState = getAllBoardGames()
            })

        Spacer(modifier = Modifier.height(16.dp))

        LazyRow(
            contentPadding = PaddingValues(
                horizontal
                = 16.dp
            ),
            horizontalArrangement =
                Arrangement.spacedBy(16.dp)
        ) {
            items(gamesPublisherState) { gamePublisher ->
                GamePublisherCard(gamePublisher) {
                    boardGamesListState =
                        getBoardGamesBy(it)
                }

            }
        }


        if(boardGamesListState.isEmpty()){
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment =
                    Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Nenhum jogo encontrado",
                            tint =
                            MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(64.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Nenhum jogo encontrado",
                    style =
                        MaterialTheme.typography.bodyLarge,
                    color =
                        MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    } else {
        Spacer(modifier = Modifier.height(16.dp))
        LazyColumn(modifier =
            Modifier.fillMaxWidth().padding(8.dp)) {
            items(boardGamesListState) { game ->
                BoardGameCardList(game)
            }
        }
    }
    }


}

@Preview(showBackground = true)
@Composable
fun BoardGameScreenPreview(modifier: Modifier = Modifier) {
    LudoBoardgamesTheme { BoardGameScreen(modifier) }
}
