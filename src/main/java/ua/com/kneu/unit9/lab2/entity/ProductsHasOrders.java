package ua.com.kneu.unit9.lab2.entity;

public class ProductsHasOrders {

    private Long id;
    private Products product;
    private Orders order;
    private short quantity;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ProductsHasOrders() {
    }

    public ProductsHasOrders(Products product, Orders order, short quantity) {
        this.product = product;
        this.order = order;
        this.quantity = quantity;
    }

    public Products getProduct() {
        return product;
    }

    public void setProduct(Products product) {
        this.product = product;
    }

    public Orders getOrder() {
        return order;
    }

    public void setOrder(Orders order) {
        this.order = order;
    }

    public short getQuantity() {
        return quantity;
    }

    public void setQuantity(short quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "ProductsHasOrders{" +
                "product=" + product +
                ", order=" + order +
                ", quantity=" + quantity +
                '}';
    }
}
