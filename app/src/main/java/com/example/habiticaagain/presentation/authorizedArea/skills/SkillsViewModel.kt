package com.example.habiticaagain.presentation.authorizedArea.skills

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SkillsViewModel @Inject constructor(
  private val skillRepository : SkillRepository
) : ViewModel() {

  init {
      viewModelScope.launch {
       state = skillRepository.getSkills().toString()
      }
  }

    var state by mutableStateOf("")
    private set


}