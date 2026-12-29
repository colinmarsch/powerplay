package ca.colinmarsch.core.domain

import ca.colinmarsch.core.models.Team

interface TeamRepository {
    fun getTeam(id: String): Team
}