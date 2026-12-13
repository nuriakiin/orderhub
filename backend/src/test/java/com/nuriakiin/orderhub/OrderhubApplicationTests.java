package com.nuriakiin.orderhub;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class OrderhubApplicationTests {

	@Autowired
	private MockMvcTester mvc;

	@Autowired
	private JdbcTemplate jdbc;

	@Test
	void listsProductsFromMigratedTable() {
		jdbc.update("INSERT INTO product (sku, name, unit_price) VALUES ('CBL-001', 'NYM 3x2.5 kablo', 149.90)");

		assertThat(mvc.get().uri("/api/products")).hasStatusOk().bodyJson().isLenientlyEqualTo("""
				[{"sku": "CBL-001", "name": "NYM 3x2.5 kablo", "unitPrice": 149.90, "active": true}]
				""");
	}

	@Test
	void errorsAreProblemDetails() {
		assertThat(mvc.get().uri("/api/unknown")).hasStatus(HttpStatus.NOT_FOUND)
			.hasContentType(MediaType.APPLICATION_PROBLEM_JSON);
	}

}
