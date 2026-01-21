package de.imedia24.shop.controller

import de.imedia24.shop.domain.product.ProductCreateRequest
import de.imedia24.shop.domain.product.ProductResponse
import de.imedia24.shop.domain.product.ProductUpdateRequest
import de.imedia24.shop.service.ProductService
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import javax.websocket.server.PathParam

@RestController
class ProductController(private val productService: ProductService) {

    private val logger = LoggerFactory.getLogger(ProductController::class.java)!!

    @GetMapping("/products/{sku}", produces = ["application/json;charset=utf-8"])
    fun findProductsBySku(
        @PathVariable("sku") sku: String
    ): ResponseEntity<ProductResponse> {
        logger.info("Request for product $sku")

        val product = productService.findProductBySku(sku)
        return if(product == null) {
            ResponseEntity.notFound().build()
        } else {
            ResponseEntity.ok(product)
        }
    }

    @GetMapping("/products", produces = ["application/json;charset=utf-8"])
    fun findProductsBySkus(@RequestParam skus: List<String>) : ResponseEntity<List<ProductResponse>> {
        logger.info("Request for products by $skus")
        val products = productService.findProductsBySkus(skus)
        return ResponseEntity.ok(products);

    }

    @GetMapping("/products/search", produces = ["application/json;charset=utf-8"])
    fun searchProducts(
        @RequestParam name: String?,
        @RequestParam description: String?) : ResponseEntity<List<ProductResponse>> {
        if (name.isNullOrBlank() && description.isNullOrBlank()) {
            return ResponseEntity.badRequest().build()
        }
        val products = productService.searchProducts(name, description)
        return ResponseEntity.ok(products);
    }

    @PostMapping("/product", consumes = ["application/json"], produces = ["application/json;charset=utf-8"])
    fun createProduct(
        @RequestBody request: ProductCreateRequest
    ): ResponseEntity<ProductResponse> {
        val created = productService.createProduct(request)
            ?: return ResponseEntity.status(HttpStatus.CONFLICT).build()

        return ResponseEntity.status(HttpStatus.CREATED).body(created)
    }

    @PatchMapping("/product/{sku}", consumes = ["application/json"], produces = ["application/json;charset=utf-8"])
    fun updateProductPartially(
        @PathVariable("sku") sku: String,
        @RequestBody request: ProductUpdateRequest
    ): ResponseEntity<ProductResponse> {
        val updated = productService.updateProductPartially(sku, request)
            ?: return ResponseEntity.notFound().build()

        return ResponseEntity.ok(updated)
    }
}
