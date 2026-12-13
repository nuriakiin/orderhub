package com.nuriakiin.orderhub;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
class ProductController {

	private final ProductRepository products;

	ProductController(ProductRepository products) {
		this.products = products;
	}

	@GetMapping
	List<ProductResponse> list() {
		return products.findAll(Sort.by("sku")).stream().map(ProductResponse::from).toList();
	}

	record ProductResponse(Long id, String sku, String name, BigDecimal unitPrice, boolean active) {

		static ProductResponse from(Product product) {
			return new ProductResponse(product.getId(), product.getSku(), product.getName(), product.getUnitPrice(),
					product.isActive());
		}

	}

}
