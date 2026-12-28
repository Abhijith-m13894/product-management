package com.example.product.service;
import com.example.product.dto.ProductRequest;
import com.example.product.entity.Product;
import com.example.product.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    @Mock ProductRepository repository;
    @InjectMocks ProductService service;
    @Test void createShouldSaveProduct() {
        ProductRequest request = new ProductRequest("Keyboard", "Mechanical keyboard", new BigDecimal("2499.00"), 10);
        Product saved = new Product(request.name(), request.description(), request.price(), request.quantity());
        when(repository.save(any(Product.class))).thenReturn(saved);
        Product result = service.create(request);
        assertEquals("Keyboard", result.getName());
        assertEquals(new BigDecimal("2499.00"), result.getPrice());
        verify(repository).save(any(Product.class));
    }
}
