package de.imedia24.shop.service

import de.imedia24.shop.db.entity.ProductEntity
import de.imedia24.shop.db.repository.ProductRepository
import de.imedia24.shop.domain.product.ProductCreateRequest
import de.imedia24.shop.domain.product.ProductResponse
import de.imedia24.shop.domain.product.ProductResponse.Companion.toProductResponse
import de.imedia24.shop.domain.product.ProductUpdateRequest
import org.springframework.stereotype.Service
import java.time.ZonedDateTime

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

    fun createProduct(request: ProductCreateRequest): ProductResponse? {
        if (productRepository.existsById(request.sku)) {
            return null
        }

        val now = ZonedDateTime.now()
        val entity = ProductEntity(
            sku = request.sku,
            name = request.name,
            description = request.description,
            price = request.price,
            stock = request.stock ?: 0,
            createdAt = now,
            updatedAt = now
        )

        return productRepository.save(entity).toProductResponse()
    }

    fun updateProductPartially(sku: String, request: ProductUpdateRequest): ProductResponse? {
        val existing = productRepository.findBySku(sku) ?: return null
        val updated = existing.copy(
            name = request.name ?: existing.name,
            description = request.description ?: existing.description,
            price = request.price ?: existing.price,
            stock = request.stock ?: existing.stock,
            updatedAt = ZonedDateTime.now()
        )

        return productRepository.save(updated).toProductResponse()
    }
}
