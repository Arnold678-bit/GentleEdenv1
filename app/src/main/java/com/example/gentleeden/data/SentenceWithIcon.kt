package com.example.gentleeden.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.SelfImprovement


object SentenceWithIcon {
    val iconSentences = listOf(
        IconSentence(
            icon = Icons.Default.SelfImprovement,
            sentence = "Mindful movement guided by certified experts"
        ),
        IconSentence(
            icon = Icons.Default.School,
            sentence = "Science-backed insight and compassionate instruction"
        ),
        IconSentence(
            icon = Icons.Default.Favorite,
            sentence = "Heart-centered sessions that meet you where you are"
        )
    )
}