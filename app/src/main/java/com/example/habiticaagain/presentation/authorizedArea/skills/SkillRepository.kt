package com.example.habiticaagain.presentation.authorizedArea.skills

import com.example.habiticaagain.data.dataremote.modelsRemote.content.ContentSpell

interface SkillRepository {
    suspend fun getSkills() : List<ContentSpell>
}