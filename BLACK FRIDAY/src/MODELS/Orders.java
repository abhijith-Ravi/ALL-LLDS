package MODELS;

import java.time.LocalDate;

public class Orders {
    private String order_id;
    private String customer_id;
    private Product product;
    private int quantity;
    private LocalDate order_date;

    public Orders(String order_id, String customer_id, Product product, int quantity, LocalDate order_date) {

        this.order_id = order_id;
        this.customer_id = customer_id;
        this.product = product;
        this.quantity = quantity;
        this.order_date = order_date;
    }

    public String getOrder_id() {
        return order_id;
    }

    public void setOrder_id(String order_id) {
        this.order_id = order_id;
    }

    public String getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(String customer_id) {
        this.customer_id = customer_id;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public LocalDate getOrder_date() {
        return order_date;
    }

    public void setOrder_date(LocalDate order_date) {
        this.order_date = order_date;
    }
}
