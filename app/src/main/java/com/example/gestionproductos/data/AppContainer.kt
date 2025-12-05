package com.example.gestionproductos.data


import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlin.getValue

interface AppContainer {
    val productRepository: ProductRepository
}

class DefaultAppContainer : AppContainer{
    // URL completa
    // https://dummyjson.com/products?limit=30&skip=30&select=id,title,description,category,stock,price,sku,availabilityStatus,images,thumbnail"

    private val baseUrl = "https://dummyjson.com/"

    private val json = Json{
        ignoreUnknowKeys = true
        isLenient = true
        prettyPrint = false
        explicitNulls = false
    }

    private val retrofit: Retrofit = Retrofit.Builder()
        .addConverterFactory(
            json.asConverterFactory("application/json".toMediaType())
        )
        .baseUrl(baseUrl)
        .build()

    private val retrofitService: ProductApiRepository by lazy{
        retrofit.create(ProductApiService::class.java)
    }

    override val productRepository: ProductRepository by lazy{
        NetworkProductRepository(retrofitService)
    }
}