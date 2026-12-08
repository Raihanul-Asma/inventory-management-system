package com.inventory.inventory;
import java.util.Optional;
import java.util.List;
import com.inventory.inventory.service.ProductService;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
@RestController
public class ProductController {
    private final ProductService service;

public ProductController(ProductService service) {
 
    this.service = service;
}
    
    @DeleteMapping("/products/{id}")
public ResponseEntity<Void> deleteProduct(
        @PathVariable("id") int id) {

    boolean deleted = service.deleteProduct(id);

    if (deleted) {
        return ResponseEntity.noContent().build();
    }

    return ResponseEntity.notFound().build();
}
@PutMapping("/products/{id}")
public ResponseEntity<Product> updateProduct(
        @PathVariable("id") int id,
        @RequestBody Product updatedProduct) {

    if (updatedProduct.getId() != null &&
        updatedProduct.getId() != id) {

        return ResponseEntity.badRequest().build();
    }

    try {
        Optional<Product> product =
                service.updateProduct(id, updatedProduct);

        if (product.isPresent()) {
            return ResponseEntity.ok(product.get());
        }

        return ResponseEntity.notFound().build();

    } catch (IllegalArgumentException e) {
        return ResponseEntity.badRequest().build();
    }
}
    @PostMapping("/products")
public ResponseEntity<Product> addProduct(
        @RequestBody Product product) {

    try {
        Product savedProduct = service.addProduct(product);

        return ResponseEntity.status(HttpStatus.CREATED)
                             .body(savedProduct);

    } catch (IllegalArgumentException e) {
        return ResponseEntity.badRequest().build();
    }
}
    @GetMapping("/products")
public List<Product> getProducts(
        @RequestParam(value = "maxPrice", required = false)
        Double maxPrice,

        @RequestParam(value = "availability", required = false)
        Boolean availability) {

    return service.getProducts(maxPrice, availability);
}
    @GetMapping("/products/{id}")
public ResponseEntity<Product> getProductById(
        @PathVariable("id") int id) {

    Optional<Product> product = service.getProductById(id);

    if (product.isPresent()) {
        return ResponseEntity.ok(product.get());
    }

    return ResponseEntity.notFound().build();
}
    @GetMapping("/products/count")
public ResponseEntity<Long> getProductCount() {
    return ResponseEntity.ok(service.getProductCount());
}
    
}