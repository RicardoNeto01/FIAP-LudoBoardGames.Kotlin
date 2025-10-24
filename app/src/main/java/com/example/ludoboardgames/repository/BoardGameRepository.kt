package com.example.ludoboardgames.repository

import com.example.ludoboardgames.models.BoardGame
import com.example.ludoboardgames.models.GamePublisher

fun getAllBoardGames(): List<BoardGame> {
    return listOf(
        BoardGame("Azul", listOf(Asmodee)),
        BoardGame("Ticket To Ride",
            listOf(Asmodee)),
        BoardGame("Quem Foi?",
            listOf(PaperGames)),
    )
}
fun getBoardGamesBy(gamePublisher: GamePublisher): List<BoardGame> {
    return getAllBoardGames().filter {

        it.gamesPublisher.contains(gamePublisher)
    }
}
fun getBoardGamesBy(title: String): List<BoardGame> {
    return getAllBoardGames().filter {
        it.title.startsWith(prefix = title, ignoreCase = true)
    }
}