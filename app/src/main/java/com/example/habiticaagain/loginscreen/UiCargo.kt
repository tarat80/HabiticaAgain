package com.example.habiticaagain.loginscreen

interface UiCargo {

    fun unpack(ui: Ui)

    data class Name(private val string: String) : UiCargo {
        override fun unpack(ui: Ui) =ui.onName(string)
    }

    data class Password(private val string: String) : UiCargo {
        override fun unpack(ui: Ui) =ui.onPassword(string)
    }

    data class RepeatedPassword(private val string: String) : UiCargo {
        override fun unpack(ui: Ui) = ui.onRepeatPass(string)
    }

    data class Email(private val string: String) : UiCargo {
        override fun unpack(ui: Ui)= ui.onEmail(string)
    }

    object Button : UiCargo {
        override fun unpack(ui: Ui) {
            TODO("Not yet implemented")
        }
    }
}