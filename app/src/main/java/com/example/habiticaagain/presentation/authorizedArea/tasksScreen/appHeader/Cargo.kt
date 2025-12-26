package com.example.habiticaagain.presentation.authorizedArea.tasksScreen.appHeader

import com.example.habiticaagain.data.localdatabase.modelsLocal.user.UserFromBase

interface Cargo {

    fun <T : Any> combine(mapper: Mapper<T>, previousState: T): T

    interface Mapper<T : Any> {
        fun onSuccess(data: UserFromBase, previousState: T): T
        fun onLoading(isLoading: Boolean, previousState: T): T
        fun onBlank(previousState: T): T
    }

    data class Loading(private val isLoading: Boolean) : Cargo {
        override fun <T : Any> combine(mapper: Mapper<T>, previousState: T): T =
            mapper.onLoading(isLoading, previousState)
    }

    data class Success(private val data: UserFromBase) : Cargo {
        override fun <T : Any> combine(mapper: Mapper<T>, previousState: T): T =
            mapper.onSuccess(data, previousState)
    }

    object BlankResult : Cargo {
        override fun <T : Any> combine(mapper: Mapper<T>, previousState: T): T =
            mapper.onBlank(previousState)
    }
}

