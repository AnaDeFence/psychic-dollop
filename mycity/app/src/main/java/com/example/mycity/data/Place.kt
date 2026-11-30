package com.example.mycity.data

data class Place(
    val id: Int,
    val category: Category,
    val nameRes: Int,
    val descriptionRes: Int,
    val addressRes: Int,
    val imageRes: Int? = null,   // null → покажем иконку категории
)