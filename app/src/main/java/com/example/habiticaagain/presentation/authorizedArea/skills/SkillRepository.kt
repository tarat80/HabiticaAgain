package com.example.habiticaagain.presentation.authorizedArea.skills

import com.example.habiticaagain.data.dataremote.modelsRemote.Spell

interface SkillRepository {
    suspend fun getSkills() : List<Spell>
}