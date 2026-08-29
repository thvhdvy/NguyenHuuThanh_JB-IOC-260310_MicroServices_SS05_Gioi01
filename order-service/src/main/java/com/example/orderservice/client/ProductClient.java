package com.example.orderservice.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import com.example.orderservice.dto.ProductDTO;
import com.example.orderservice.exception.ProductNotFoundException;
import com.example.orderservice.exception.ProductServiceUnavailableException;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ProductClient {

    private final RestTemplate restTemplate;

    public ProductDTO getProduct(Long productId) {
        String targetUrl = "http://product-service/api/v1/products/" + productId;
        try {
            return restTemplate.getForObject(targetUrl, ProductDTO.class);
        } catch (HttpClientErrorException.NotFound e) {
            throw new ProductNotFoundException("Product not found with id " + productId);
        } catch (ResourceAccessException e) {
            // Eureka van con giu instance nay (chua evict) nhung goi thuc te bi tu choi ket noi
            throw new ProductServiceUnavailableException("Hệ thống đang quá tải, yêu cầu của bạn đã được ghi nhận nhưng chưa thể hoàn tất kiểm tra kho. Vui lòng quay lại sau 1 phút.");
        }
    }
}
