package com.example.habiticaagain.presentation.loginscreen

interface Ui {
    fun onName(string: String)
    fun onPassword(string: String)
    fun onRepeatPass(string: String)
    fun onEmail(string: String)
    fun onButtonClk()
    fun onScreenLoaded()
}