package com.inventory.inventory.dto;

public class ProductResponse {

    private Integer id;
    private String name;
    private double price;
    private int stockQuantity;

    public ProductResponse(
            Integer id,
            String name,
            double price,
            int stockQuantity) {

        this.id = id;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }
}