package com.example.lab01.model;

import com.example.lab01.model.Product;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController // Каже Spring'у, що це веб-контролер
@RequestMapping("/products") // Базова адреса для всіх запитів
public class ProductController {

    // "База даних" у пам'яті (список)
    private final List<Product> products = new ArrayList<>();

    // 1. GET /products — Отримати всі об'єкти [cite: 40]
    @GetMapping
    public List<Product> getAllProducts() {
        return products;
    }

    // 2. GET /products/{id} — Отримати об'єкт за ID [cite: 41]
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null); // Поверне null, якщо не знайдено (можна покращити обробку помилок)
    }

    // 3. POST /products — Створити об'єкт [cite: 39]
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        products.add(product);
        return product;
    }

    // 4. PUT /products/{id} — Оновити об'єкт [cite: 43]
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product updatedProduct) {
        Optional<Product> existingProduct = products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();

        if (existingProduct.isPresent()) {
            Product product = existingProduct.get();
            product.setName(updatedProduct.getName());
            product.setPrice(updatedProduct.getPrice());
            return product;
        }
        return null; // Або кинути помилку 404
    }

    // 5. DELETE /products/{id} — Видалити об'єкт [cite: 45]
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        boolean removed = products.removeIf(p -> p.getId().equals(id));
        return removed ? "Product deleted" : "Product not found";
    }
}