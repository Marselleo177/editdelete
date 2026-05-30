package com.ppb.genap2024.k2latihanapi.model

import com.google.gson.annotations.SerializedName

data class User(
    val id: Int,
    val name: String,
    val email: String,

    @SerializedName("email_verified_at")
    val emailVerifiedAt: String? = null
)
