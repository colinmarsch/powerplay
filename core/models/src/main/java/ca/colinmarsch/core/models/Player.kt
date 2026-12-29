package ca.colinmarsch.core.models

data class Player(
    val id: String,
    val name: String,
    val imageUrl: String,
    val number: Int,
    val position: PlayerPosition,
)