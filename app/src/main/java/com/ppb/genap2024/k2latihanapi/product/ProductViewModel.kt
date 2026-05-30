package com.ppb.genap2024.k2latihanapi.product

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ppb.genap2024.k2latihanapi.api.ApiService
import com.ppb.genap2024.k2latihanapi.model.Product
import com.ppb.genap2024.k2latihanapi.model.ProductBody
import kotlinx.coroutines.launch

class ProductViewModel(private val apiService: ApiService) : ViewModel() {

    private val _products = MutableLiveData<List<Product>?>()
    val products: LiveData<List<Product>?> = _products

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String>()
    val errorMessage: LiveData<String> = _errorMessage

    private val _successMessage = MutableLiveData<String>()
    val successMessage: LiveData<String> = _successMessage


    fun getProductsFromAPI() {
        _isLoading.postValue(true)
        viewModelScope.launch {
            try {
                val response = apiService.getProducts()
                Log.d("API_PRODUCT", "Response Code: ${response.code()}")

                if (response.isSuccessful) {
                    val body = response.body()
                    Log.d("API_PRODUCT", "Response Body: $body")

                    val listData = body?.data
                    if (!listData.isNullOrEmpty()) {
                        _products.postValue(listData)
                    } else {
                        Log.e("API_PRODUCT", "Data is null or empty")
                        _errorMessage.postValue("Data produk kosong")
                    }
                } else {
                    val errorMsg = response.errorBody()?.string()
                    Log.e("API_PRODUCT", "Error Body: $errorMsg")

                    when (response.code()) {
                        401 -> _errorMessage.postValue("Sesi habis, silakan login kembali")
                        404 -> _errorMessage.postValue("Endpoint tidak ditemukan (404)")
                        else -> _errorMessage.postValue("Gagal: ${response.code()}")
                    }
                }
            } catch (e: Exception) {
                // Jika masuk ke sini, biasanya karena kesalahan tipe data di Model (Parsing Error)
                Log.e("API_PRODUCT", "Exception: ${e.localizedMessage}")
                _errorMessage.postValue("Kesalahan Data: ${e.localizedMessage}")
            } finally {
                _isLoading.postValue(false)
            }
        }
    }

    fun addProduct(body: ProductBody) {
        _isLoading.value = true
        viewModelScope.launch {
            try {
                val response = apiService.createProduct(body)
                if (response.isSuccessful) {
                    _successMessage.value = "Produk Berhasil ditambahkan"
                } else {
                    _errorMessage.value = "Gagal Menambah Produk"
                }
            } catch (e: Exception) {
                _errorMessage.value = "Error Koneksi : ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
}