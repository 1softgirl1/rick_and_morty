package com.example.rick_and_morty.ui.characters
import com.example.rick_and_morty.data.model.Character


data class CharactersState(
    val characters: List<Character> = emptyList(),
    val page: Int = 1,
    val hasMore: Boolean = true,
    val isLoading: Boolean = false,
    val error: String? = null
)
