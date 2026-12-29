package ca.colinmarsch.powerplay

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import ca.colinmarsch.core.models.Player
import ca.colinmarsch.core.models.PlayerPosition
import ca.colinmarsch.core.models.Team
import ca.colinmarsch.feature.teams.RosterScreen
import kotlin.uuid.Uuid

class MainActivity : ComponentActivity() {
    private val emptyTeam = Team(
        name = "Empty Team",
        players = emptyList()
    )
    private val demoTeam = Team(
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
                name = "Player Eight",
                imageUrl = "",
                number = 91,
                position = PlayerPosition.Goalie,
            ),
        )
    )

    private val teamList = listOf(demoTeam)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                RosterScreen(demoTeam)
            }
        }
    }
}
