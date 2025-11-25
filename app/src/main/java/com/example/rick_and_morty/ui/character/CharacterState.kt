package com.example.rick_and_morty.ui.character

import com.example.rick_and_morty.data.model.Character

data class CharacterState(
    val isLoading: Boolean = false,
    val character: Character? = null,
    val error: String? = null
)
