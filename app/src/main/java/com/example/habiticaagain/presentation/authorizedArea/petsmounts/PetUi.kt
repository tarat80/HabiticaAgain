package com.example.habiticaagain.presentation.authorizedArea.petsmounts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

interface PetUi{

    @Composable
    fun Show()

    data class IsOwned(
        val type: String,
        val text: String,
    ) : PetUi {

        @Composable
        override fun Show() {
            Column(
                Modifier.fillMaxWidth().background(Color.Green.copy(alpha = 0.5f))
            ) {
                Text(text=this@IsOwned.text)
            }
        }
    }

    data class IsAbleTO(
        val type: String,
        val potion : String,
        val egg : String,
        val text: String,
    ) : PetUi {
        @Composable
        override fun Show() {
            Column(
                Modifier.fillMaxWidth().background(Color.Green.copy(alpha = 0.1f))
            ) {
                Text(text=this@IsAbleTO.text)
            }
        }
    }

    data class HaveEgg(
        val type: String,
        val potion : String,
        val egg : String,
        val text: String,
    ) : PetUi {
        @Composable
        override fun Show() {
            Column(
                Modifier.fillMaxWidth().background(Color.Yellow.copy(alpha = 0.1f))
            ) {
                Text(text=this@HaveEgg.text)
            }
        }
    }

    data class HaveHPot(
        val type: String,
        val potion : String,
        val egg : String,
        val text: String,
    ) : PetUi {
        @Composable
        override fun Show() {
            Column(
                Modifier.fillMaxWidth().background(Color.Yellow.copy(alpha = 0.1f))
            ) {
                Text(text=this@HaveHPot.text)
            }
        }
    }

    data class NoEggNoPot(
        val type: String,
        val potion : String,
        val egg : String,
        val text: String,
    ) : PetUi {
        @Composable
        override fun Show() {
            Column(
                Modifier.fillMaxWidth()
                    .background(Color.Red.copy(alpha = 0.1f))
            ) {
                Text(text=this@NoEggNoPot.text)
            }
        }
    }

    data class NoHatch(
        val type: String,
        val text: String,
    ) : PetUi {
        @Composable
        override fun Show() {
            Column(
                Modifier.fillMaxWidth()
                    .background(Color.Gray.copy(alpha = 0.5f))
            ) {
                Text(text=this@NoHatch.text)
            }
        }
    }
}












