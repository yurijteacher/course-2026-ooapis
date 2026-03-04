package ua.com.kneu.unit9.lab2.entity;

import java.math.BigDecimal;
import java.util.List;


public class Products {

    private Long id;
    private String name;
    private String description;
    private String image;
    private BigDecimal price;

    private Categories category;

    private List<ProductsHasOrders> productsHasOrders;

    public List<ProductsHasOrders> getProductsHasOrders() {
        return productsHasOrders;
    }

    public void setProductsHasOrders(List<ProductsHasOrders> productsHasOrders) {
        this.productsHasOrders = productsHasOrders;
    }

    public Products() {
    }

    public Products(Long id, String name, String description, String image, BigDecimal price, Categories category) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.image = image;
        this.price = price;
        this.category = category;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Categories getCategory() {
        return category;
    }

    public void setCategory(Categories category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "Products{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", image='" + image + '\'' +
                ", price=" + price +
                ", category=" + category +
                '}';
    }
}
