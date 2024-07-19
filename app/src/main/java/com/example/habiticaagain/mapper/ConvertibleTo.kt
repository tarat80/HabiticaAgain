package com.example.habiticaagain.mapper

interface ConvertibleTo<T> {
    fun convertTo(): T?
}