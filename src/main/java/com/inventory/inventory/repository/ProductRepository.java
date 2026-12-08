package com.inventory.inventory.repository;

import com.inventory.inventory.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository
        extends JpaRepository<Product, Integer> {

    List<Product> findByPriceLessThanEqual(double price);

    List<Product> findByStockQuantityGreaterThan(int stock);

    List<Product> findByStockQuantity(int stock);

    List<Product>
        findByPriceLessThanEqualAndStockQuantityGreaterThan(
            double price, int stock);

    List<Product>
        findByPriceLessThanEqualAndStockQuantity(
            double price, int stock);
}