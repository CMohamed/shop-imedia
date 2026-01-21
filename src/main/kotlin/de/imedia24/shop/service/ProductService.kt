package de.imedia24.shop.service

import de.imedia24.shop.db.entity.ProductEntity
import de.imedia24.shop.db.repository.ProductRepository
import de.imedia24.shop.domain.product.ProductResponse
import de.imedia24.shop.domain.product.ProductResponse.Companion.toProductResponse
import org.springframework.stereotype.Service

@Service
class ProductService(private val productRepository: ProductRepository) {

    fun findProductBySku(sku: String): ProductResponse? {
        return productRepository.findBySku(sku)?.toProductResponse()
    }

    fun findProductsBySkus(skus: List<String>): List<ProductResponse> {
        if (skus.isEmpty()) {
            // we may return all products, but that could be a performance issue
            return emptyList()
        }
        return productRepository.findAllById(skus).map { it.toProductResponse() }
    }

    fun searchProducts(name: String?, description: String?): List<ProductResponse> {
        if (name.isNullOrBlank() && description.isNullOrBlank()) {
            return emptyList()
        }
        var products: List<ProductEntity> = emptyList();
        if (!name.isNullOrBlank() && !description.isNullOrBlank()) {
            products = productRepository.findByNameContainingIgnoreCaseAndDescriptionContainingIgnoreCase(name, description)
        } else if (!name.isNullOrBlank()) {
            products = productRepository.findByNameContainingIgnoreCase(name)
        } else if (!description.isNullOrBlank()) {
            products = productRepository.findByDescriptionContainingIgnoreCase(description)
        }
        return products.map { it.toProductResponse() }
    }
}
