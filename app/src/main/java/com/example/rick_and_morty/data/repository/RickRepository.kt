package com.example.rick_and_morty.data.repository

import com.example.rick_and_morty.data.api.RickMortyApi
import com.example.rick_and_morty.data.model.Character
import com.example.rick_and_morty.data.model.CharactersResponse

interface RickRepository {
    suspend fun getCharacters(page: Int): CharactersResponse
    suspend fun getCharacter(id: Int): Character
}

class RickRepositoryImpl(
    private val api: RickMortyApi
) : RickRepository {

    override suspend fun getCharacters(page: Int) =
        api.getCharacters(page)

    override suspend fun getCharacter(id: Int): Character =
        api.getCharacter(id)
}
