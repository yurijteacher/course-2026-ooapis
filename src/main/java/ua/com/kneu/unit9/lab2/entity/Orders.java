package ua.com.kneu.unit9.lab2.entity;

import java.util.Date;
import java.util.List;

public class Orders {

    private Long id;
    private Date dateCreated;
    private String delivery;
    private String payment;
    private boolean status;

    private Customers customer;

    private List<ProductsHasOrders> productsHasOrderList;

    public List<ProductsHasOrders> getProductsHasOrderList() {
        return productsHasOrderList;
    }

    public void setProductsHasOrderList(List<ProductsHasOrders> productsHasOrderList) {
        this.productsHasOrderList = productsHasOrderList;
    }

    @Override
    public String toString() {
        return "Orders{" +
                "customer=" + customer +
                ", id=" + id +
                ", dateCreated=" + dateCreated +
                ", delivery='" + delivery + '\'' +
                ", payment='" + payment + '\'' +
                ", status=" + status +
                '}';
    }

    public Orders() {
    }

    public Orders(Customers customer, Long id, Date dateCreated, String delivery, String payment, boolean status) {
        this.customer = customer;
        this.id = id;
        this.dateCreated = dateCreated;
        this.delivery = delivery;
        this.payment = payment;
        this.status = status;
    }

    public Customers getCustomer() {
        return customer;
    }

    public void setCustomer(Customers customer) {
        this.customer = customer;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(Date dateCreated) {
        this.dateCreated = dateCreated;
    }

    public String getDelivery() {
        return delivery;
    }

    public void setDelivery(String delivery) {
        this.delivery = delivery;
    }

    public String getPayment() {
        return payment;
    }

    public void setPayment(String payment) {
        this.payment = payment;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}
