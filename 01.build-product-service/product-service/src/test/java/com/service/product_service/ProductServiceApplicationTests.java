package com.service.product_service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.service.product_service.dto.ProductResponse;
import com.service.product_service.repository.ProductReps;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.testcontainers.containers.MongoDBContainer;
import org.testcontainers.junit.jupiter.Container;

import java.math.BigDecimal;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
class ProductServiceApplicationTests {

	@Container
	static MongoDBContainer mongoDBContainer = new MongoDBContainer("mongo:4.4.2");
	@Autowired
	private MockMvc mockMvc;
	@Autowired
	private ObjectMapper objectMapper;
	@Autowired
	private ProductReps productReps;


	@DynamicPropertySource
	static void setProperties(DynamicPropertyRegistry dynamicPropertyRegistry) {
		dynamicPropertyRegistry.add("spring.data.mongodb.uri", mongoDBContainer::getReplicaSetUrl);
	}

	@Test
	void shouldCreateProduct() throws Exception {
		mockMvc.perform(
						MockMvcRequestBuilders.post("/api/v1/product")
								.contentType(MediaType.APPLICATION_JSON)
								.content(objectMapper.writeValueAsString(getProductRequest()))).
				andExpect(status().isCreated());
	}

	private ProductResponse getProductRequest() {
		return ProductResponse.builder()
				.name("iphone 13")
				.description("Latest model")
				.price(BigDecimal.valueOf(1199.99))
				.build();
	}

}
