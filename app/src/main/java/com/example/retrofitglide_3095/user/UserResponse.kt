package com.example.retrofitglide_3095.user

data class UserResponse(
    val data: List<User>
)

data class User(
    val id: Int,
    val email: String,
    val first_name: String,
    val last_name: String,
    val avatar: String
)

