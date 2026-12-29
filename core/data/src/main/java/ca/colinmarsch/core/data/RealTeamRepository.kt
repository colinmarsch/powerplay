package ca.colinmarsch.core.data

import ca.colinmarsch.core.domain.TeamRepository
import ca.colinmarsch.core.models.Player
import ca.colinmarsch.core.models.PlayerPosition
import ca.colinmarsch.core.models.Team
import kotlin.uuid.Uuid

class RealTeamRepository: TeamRepository {
    private val emptyTeam = Team(
        id = "empty",
        name = "Empty Team",
        players = emptyList()
    )
    private val demoTeam = Team(
        id = "demo",
        name = "Demo Team",
        players = listOf(
            Player(
                id = Uuid.random().toString(),
                name = "Player One",
                imageUrl = "",
                number = 81,
                position = PlayerPosition.Forward,
            ),
            Player(
                id = Uuid.random().toString(),
                name = "Player Two",
                imageUrl = "",
                number = 74,
                position = PlayerPosition.Goalie,
            ),
            Player(
                id = Uuid.random().toString(),
                name = "Player Three",
                imageUrl = "",
                number = 91,
                position = PlayerPosition.Forward,
            ),
            Player(
                id = Uuid.random().toString(),
                name = "Player Nen",
                imageUrl = "",
                number = 91,
                position = PlayerPosition.Forward,
            ),
            Player(
                id = Uuid.random().toString(),
                name = "Player Cinq",
                imageUrl = "",
                number = 91,
                position = PlayerPosition.Forward,
            ),
            Player(
                id = Uuid.random().toString(),
                name = "Player Neuf",
                imageUrl = "",
                number = 91,
                position = PlayerPosition.Forward,
            ),
            Player(
                id = Uuid.random().toString(),
                name = "Player Ninety",
                imageUrl = "",
                number = 91,
                position = PlayerPosition.Defence,
            ),
            Player(
                id = Uuid.random().toString(),
                name = "Player Eighty-Five",
                imageUrl = "",
                number = 91,
                position = PlayerPosition.Forward,
            ),
            Player(
                id = Uuid.random().toString(),
                name = "Player Seven",
                imageUrl = "",
                number = 91,
                position = PlayerPosition.Forward,
            ),
            Player(
                id = Uuid.random().toString(),
                name = "Player Four",
                imageUrl = "",
                number = 91,
                position = PlayerPosition.Forward,
            ),
            Player(
                id = Uuid.random().toString(),
                name = "Player Sixteen",
                imageUrl = "",
                number = 91,
                position = PlayerPosition.Forward,
            ),
            Player(
                id = Uuid.random().toString(),
                name = "Player Eight With A Really Long Name That is Really Long",
                imageUrl = "",
                number = 91,
                position = PlayerPosition.Goalie,
            ),
        )
    )

    private val teamList = listOf(demoTeam)

    override fun getTeam(id: String): Team {
        return demoTeam
    }
}