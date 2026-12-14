package pe.isil.easyvet

import pe.isil.easyvet.features.home.domain.Product
import pe.isil.easyvet.features.home.domain.ProductRepository

class FakeProductRepository: ProductRepository {
    override suspend fun getProducts(): List<Product> {
        TODO("Not yet implemented")
    }
}