package com.example.rick_and_morty

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.rick_and_morty.ui.character.CharacterScreen
import com.example.rick_and_morty.ui.characters.CharactersScreen
import com.example.rick_and_morty.ui.theme.Rick_and_mortyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Rick_and_mortyTheme {

                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = "characters"
                ) {

                    composable("characters") {
                        CharactersScreen { id ->
                            navController.navigate("character/$id")
                        }
                    }

                    composable("character/{id}") { backStackEntry ->
                        val id = backStackEntry.arguments?.getString("id")!!.toInt()
                        CharacterScreen(id = id, navController = navController)
                    }

                }
            }
        }
    }
}
