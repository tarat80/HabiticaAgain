package com.example.habiticaagain.presentation.loginscreen

interface UiCargo {

    fun unpack(iLoginViewModel: ILoginViewModel)

    data class Name(private val string: String) : UiCargo {
        override fun unpack(iLoginViewModel: ILoginViewModel) =iLoginViewModel.onName(string)
    }

    data class Password(private val string: String) : UiCargo {
        override fun unpack(iLoginViewModel: ILoginViewModel) =iLoginViewModel.onPassword(string)
    }

    data class RepeatedPassword(private val string: String) : UiCargo {
        override fun unpack(iLoginViewModel: ILoginViewModel) = iLoginViewModel.onRepeatPass(string)
    }

    data class Email(private val string: String) : UiCargo {
        override fun unpack(iLoginViewModel: ILoginViewModel)= iLoginViewModel.onEmail(string)
    }

    object Button : UiCargo {
        override fun unpack(iLoginViewModel: ILoginViewModel) = iLoginViewModel.onButtonClk()
    }

    object ScreenLoad: UiCargo {
        override fun unpack(iLoginViewModel: ILoginViewModel) =iLoginViewModel.onScreenLoaded()
    }
}