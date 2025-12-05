package com.example.gestionproductos.data

interface ProductRepository {
    suspend fun getProducts(): ProductResponse
}

class NetWorkProductRepository(private val productApiService: ProductApiService) : Productrepository{
    override suspend fun getProducts(): ProductResponse {
        return productApiService.getProducts(
            limit = 200,
            skip = 0,
            select = "id,title,description,category,stock,price,sku,availabilityStatus,images,thumbnail"
        )
    }
}