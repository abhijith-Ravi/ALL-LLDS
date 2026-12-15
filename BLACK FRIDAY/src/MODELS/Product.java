package MODELS;

import jdk.jfr.Category;

public class Product {
    private String product_id;
    private String product_name;
    private Category category;
    private double prize;
    private int quantity;

    public Product(String product_id, String product_name, Category category, double prize, int quantity) {
        if(product_id == null || product_id.isBlank())throw new IllegalArgumentException("Invalid ID");
        if(product_name == null || product_name.isBlank())throw new IllegalArgumentException("invalid product name");
        if(prize <= 0)throw new IllegalArgumentException("prize invalid");
        if(quantity < 0)throw new IllegalArgumentException("invalid stock");

        this.product_id = product_id;
        this.product_name = product_name;
        this.category = category;
        this.prize = prize;
        this.quantity = quantity;
    }

    public String getProduct_id() {
        return product_id;
    }

    public void setProduct_id(String product_id) {
        this.product_id = product_id;
    }

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public double getPrize() {
        return prize;
    }

    public void setPrize(double prize) {
        this.prize = prize;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
