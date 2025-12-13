package com.example.cureme.domain.model

import kotlin.random.Random

// TODO: PLEASE CHANGE ACCORDING TO YOUR PREFERENCE

data class User(
    val id: Int = Random.nextInt(), // primary key to reference appointed patient so that one patient cannot spam
    val name: String,
    val age: String,
    val bloodGroup: String?,
    val sex: Gender
)

enum class Gender {
    Male, Female
}
