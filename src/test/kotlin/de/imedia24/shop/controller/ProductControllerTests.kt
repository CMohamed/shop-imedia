package de.imedia24.shop.controller

import de.imedia24.shop.domain.product.ProductResponse
import de.imedia24.shop.service.ProductService
import org.junit.jupiter.api.Test
import org.mockito.BDDMockito.given
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.boot.test.mock.mockito.MockBean
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get
import java.math.BigDecimal

@WebMvcTest(ProductController::class)
class ProductControllerTests(
    @Autowired private val mockMvc: MockMvc
) {

    @MockBean
    private lateinit var productService: ProductService

    @Test
    fun `get products by skus returns list`() {
        val responses = listOf(
            ProductResponse(
                sku = "123",
                name = "Keyboard",
                description = "Mechanical keyboard",
                price = BigDecimal("99.99"),
                stock = 12
            ),
            ProductResponse(
                sku = "456",
                name = "Mouse",
                description = "Wireless mouse",
                price = BigDecimal("49.99"),
                stock = 4
            )
        )

        given(productService.findProductsBySkus(listOf("123", "456"))).willReturn(responses)

        mockMvc.get("/products") {
            param("skus", "123,456")
        }
            .andExpect {
                status { isOk() }
                jsonPath("$[0].sku") { value("123") }
                jsonPath("$[0].stock") { value(12) }
                jsonPath("$[1].sku") { value("456") }
                jsonPath("$[1].stock") { value(4) }
            }
    }
}