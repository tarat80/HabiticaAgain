package com.example.habiticaagain.domain.mapper

interface ConvertibleTo<T> {
    fun convertTo(): T?
}