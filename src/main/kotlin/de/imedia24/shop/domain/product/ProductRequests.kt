package de.imedia24.shop.domain.product

import java.math.BigDecimal

data class ProductCreateRequest(
    val sku: String,
    val name: String,
    val description: String? = null,
    val price: BigDecimal,
    val stock: Int? = null
)

data class ProductUpdateRequest(
    val name: String? = null,
    val description: String? = null,
    val price: BigDecimal? = null,
    val stock: Int? = null
)
