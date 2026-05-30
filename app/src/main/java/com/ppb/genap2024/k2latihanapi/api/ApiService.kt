package com.ppb.genap2024.k2latihanapi.api

import com.ppb.genap2024.k2latihanapi.model.LoginBody
import com.ppb.genap2024.k2latihanapi.model.LoginResponse
import com.ppb.genap2024.k2latihanapi.model.Product
import com.ppb.genap2024.k2latihanapi.model.ProductBody
import com.ppb.genap2024.k2latihanapi.model.ProductResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @POST("login")
    suspend fun login(@Body body: LoginBody): Response<LoginResponse>

    @POST("logout")
    suspend fun logout(): Response<Unit>

    @GET("products")
    suspend fun getProducts(): Response<ProductResponse>

    @POST("products")
    suspend fun createProduct(@Body body : ProductBody): Response<Product>
}