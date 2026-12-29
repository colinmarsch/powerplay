package ca.colinmarsch.core.models

data class Team(
    val id: String,
    val name: String,
    val players: List<Player> = emptyList(),
) {
    init {
        // Enforce all player ids must be unique
        require(players.map { it.id }.toSet().size == players.size)
    }
}