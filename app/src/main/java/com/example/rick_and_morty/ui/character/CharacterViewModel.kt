package com.example.rick_and_morty.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rick_and_morty.data.repository.RickRepository
import com.example.rick_and_morty.ui.character.CharacterState
import kotlinx.coroutines.launch

class CharacterViewModel(
    private val repo: RickRepository
) : ViewModel() {

    var state by mutableStateOf(CharacterState())
        private set

    fun loadCharacter(id: Int) {
        viewModelScope.launch {
            state = state.copy(isLoading = true, error = null)
            try {
                val character = repo.getCharacter(id)
                state = state.copy(isLoading = false, character = character)
            } catch (e: Exception) {
                state = state.copy(isLoading = false, error = e.localizedMessage ?: "Ошибка загрузки")
            }
        }
    }
}
