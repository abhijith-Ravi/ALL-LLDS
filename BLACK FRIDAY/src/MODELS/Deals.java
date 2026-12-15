package MODELS;

import java.time.LocalDate;

public class Deals {
    private String deal_id;
    private Product product;
    private double discount_pct;
    private LocalDate start_date;
    private LocalDate end_date;
    private int max_units_per_cus;

    public Deals(String deal_id, Product product, double discount_pct, LocalDate start_date, LocalDate end_date, int max_units_per_cus) {

        this.deal_id = deal_id;
        this.product = product;
        this.discount_pct = discount_pct;
        this.start_date = start_date;
        this.end_date = end_date;
        this.max_units_per_cus = max_units_per_cus;
    }

    public String getDeal_id() {
        return deal_id;
    }

    public void setDeal_id(String deal_id) {
        this.deal_id = deal_id;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public double getDiscount_pct() {
        return discount_pct;
    }

    public void setDiscount_pct(double discount_pct) {
        this.discount_pct = discount_pct;
    }

    public LocalDate getStart_date() {
        return start_date;
    }

    public void setStart_date(LocalDate start_date) {
        this.start_date = start_date;
    }

    public LocalDate getEnd_date() {
        return end_date;
    }

    public void setEnd_date(LocalDate end_date) {
        this.end_date = end_date;
    }

    public int getMax_units_per_cus() {
        return max_units_per_cus;
    }

    public void setMax_units_per_cus(int max_units_per_cus) {
        this.max_units_per_cus = max_units_per_cus;
    }
}
