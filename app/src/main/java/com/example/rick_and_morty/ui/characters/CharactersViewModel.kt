import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rick_and_morty.data.repository.RickRepository
import com.example.rick_and_morty.ui.characters.CharactersState
import kotlinx.coroutines.launch

class CharactersViewModel(
    private val repo: RickRepository
) : ViewModel() {

    var state by mutableStateOf(CharactersState())
        private set

    init {
        loadCharacters()
    }

    fun loadCharacters() {
        if (state.isLoading || !state.hasMore) return

        viewModelScope.launch {
            try {
                state = state.copy(isLoading = true)
                val result = repo.getCharacters(state.page)

                state = state.copy(
                    characters = state.characters + result.results,
                    page = state.page + 1,
                    hasMore = result.info.next != null,
                    isLoading = false
                )
            } catch (e: Exception) {
                state = state.copy(error = e.message)
            }
        }
    }
}
