package com.example.gestionproductos.data

import android.util.Log
import com.example.gestionproductos.network.ProductApiService
import kotlinx.coroutines.selects.select

interface ProductRepository {
    suspend fun getProducts(): ProductResponse
}

class NetworkProductRepository( private val productApiService: ProductApiService ) : ProductRepository {
    override suspend fun getProducts(): ProductResponse {
        return productApiService.getProducts(
            limit =  200,
            skip =  30,
            select = "id,title,description,category,stock,price,sku,availabilityStatus,images,thumbnail")
    }
}
