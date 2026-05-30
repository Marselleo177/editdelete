package com.ppb.genap2024.k2latihanapi.model

import com.google.gson.annotations.SerializedName


data class Product(
    val id: Int,
    val name: String,
    val description: String?,
    val price: String,
    val image: String?
)

data class ProductResponse(
    @SerializedName("data")
    val data: List<Product>
)