package de.imedia24.shop.db.repository

import de.imedia24.shop.db.entity.ProductEntity
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository

@Repository
interface ProductRepository : CrudRepository<ProductEntity, String> {

    fun findBySku(sku: String): ProductEntity?

    fun findByNameContainingIgnoreCase(name: String): List<ProductEntity>

    fun findByDescriptionContainingIgnoreCase(description: String): List<ProductEntity>

    fun findByNameContainingIgnoreCaseAndDescriptionContainingIgnoreCase(
        name: String,
        description: String
    ): List<ProductEntity>
}