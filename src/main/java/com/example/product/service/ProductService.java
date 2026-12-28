package com.example.product.service;
import com.example.product.dto.ProductRequest;
import com.example.product.entity.Product;
import com.example.product.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@Service
public class ProductService {
    private final ProductRepository repository;
    public ProductService(ProductRepository repository) { this.repository = repository; }
    public Product create(ProductRequest r) {
        return repository.save(new Product(r.name(), r.description(), r.price(), r.quantity()));
    }
    public List<Product> findAll() { return repository.findAll(); }
    public Product findById(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found: " + id));
    }
    public Product update(Long id, ProductRequest r) {
        Product p = findById(id);
        p.update(r.name(), r.description(), r.price(), r.quantity());
        return repository.save(p);
    }
    public void delete(Long id) { repository.delete(findById(id)); }
}
