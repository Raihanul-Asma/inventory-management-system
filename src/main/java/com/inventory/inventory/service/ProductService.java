package com.inventory.inventory.service;
import java.util.Optional;
import com.inventory.inventory.Product;
import com.inventory.inventory.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }
    public Optional<Product> getProductById(int id) {
    return repository.findById(id);
}
    @Transactional
public Optional<Product> updateProduct(
        int id, Product updatedProduct) {

    if (!isValidProduct(updatedProduct)) {
        throw new IllegalArgumentException(
            "Invalid product details"
        );
    }

    Optional<Product> existingProduct =
            repository.findById(id);

    if (existingProduct.isEmpty()) {
        return Optional.empty();
    }

    Product product = existingProduct.get();

    product.setName(updatedProduct.getName());
    product.setPrice(updatedProduct.getPrice());
    product.setStockQuantity(
        updatedProduct.getStockQuantity()
    );

    return Optional.of(product);
}
    @Transactional
public boolean deleteProduct(int id) {

    Optional<Product> product = repository.findById(id);

    if (product.isEmpty()) {
        return false;
    }

    repository.delete(product.get());

    return true;
}

    private boolean isValidProduct(Product product) {
        return product != null
            && product.getName() != null
            && !product.getName().isBlank()
            && product.getName().length() <= 100
            && Double.isFinite(product.getPrice())
            && product.getPrice() >= 0
            && product.getStockQuantity() >= 0;
    }

    public Product addProduct(Product product) {

        if (!isValidProduct(product)) {
            throw new IllegalArgumentException(
                "Invalid product details"
            );
        }

        product.setId(null);

        return repository.save(product);
    }
    public List<Product> getProducts(
        Double maxPrice, Boolean availability) {

    if (maxPrice != null) {

        if (availability == null) {
            return repository
                    .findByPriceLessThanEqual(maxPrice);
        }

        if (availability) {
            return repository
                .findByPriceLessThanEqualAndStockQuantityGreaterThan(
                    maxPrice, 0);
        }

        return repository
                .findByPriceLessThanEqualAndStockQuantity(
                    maxPrice, 0);
    }

    if (availability != null) {

        if (availability) {
            return repository
                    .findByStockQuantityGreaterThan(0);
        }

        return repository.findByStockQuantity(0);
    }

    return repository.findAll();
}
public long getProductCount() {
    return repository.count();
}
}