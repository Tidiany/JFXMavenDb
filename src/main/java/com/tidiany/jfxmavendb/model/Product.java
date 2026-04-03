package com.tidiany.jfxmavendb.model;

public class Product {
    private int id;
    private String name;
    private String description;
    private double price;
    private int stock;
    private String category;

    // Constructeurs, getters, setters
    public Product() {}
    public Product(String name, String description, double price, int stock, String category) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }

    public int id() {
        return id;
    }

    public Product setId(int id) {
        this.id = id;
        return this;
    }

    public String name() {
        return name;
    }

    public Product setName(String name) {
        this.name = name;
        return this;
    }

    public String description() {
        return description;
    }

    public Product setDescription(String description) {
        this.description = description;
        return this;
    }

    public double price() {
        return price;
    }

    public Product setPrice(double price) {
        this.price = price;
        return this;
    }

    public int stock() {
        return stock;
    }

    public Product setStock(int stock) {
        this.stock = stock;
        return this;
    }

    public String category() {
        return category;
    }

    public Product setCategory(String category) {
        this.category = category;
        return this;
    }
}
