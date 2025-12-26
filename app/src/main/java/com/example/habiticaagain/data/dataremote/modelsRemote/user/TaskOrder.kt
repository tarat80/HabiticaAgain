package com.example.habiticaagain.data.dataremote.modelsRemote.user

data class TaskOrder(
    val habits: List<String>,
    val dailies: List<String>,
    val todos: List<String>,
    val rewards : List<String>
)
