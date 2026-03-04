package ua.com.kneu.unit9.association.one_to_many;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Main {

    static void main() {

        Category category = new Category();
        category.setId(1L);
        category.setName("car");
        category.setDescription("car description");
        category.setImageUrl("/static/car.jpg");

        Product product1 = new Product();
        product1.setId(1L);
        product1.setName("Seat 2000");
        product1.setDescription("Seat 2000 description");
        product1.setImageUrl("/static/seat.jpg");
        product1.setPrice(new BigDecimal(200000));
        product1.setCategory(category);

        System.out.println(product1);

        Product product2 = new Product();
        product2.setId(2L);
        product2.setName("Seat 3000");
        product2.setDescription("Seat 3000 description");
        product2.setImageUrl("/static/seat3000.jpg");
        product2.setPrice(new BigDecimal(240000));
        product2.setCategory(category);

        List<Product> products = new ArrayList<>();

        products.add(product1);
        products.add(product2);

        category.setProducts(products);

        System.out.println(products);

        products.stream().filter(e->e.getCategory().getId().equals(1)).forEach(System.out::println);

    }

}
