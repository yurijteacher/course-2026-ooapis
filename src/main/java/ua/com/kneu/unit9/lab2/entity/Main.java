package ua.com.kneu.unit9.lab2.entity;


import java.math.BigDecimal;
import java.util.*;

public class Main {

    static void main() {

        Customers customer = new Customers();
        customer.setId(1L);
        customer.setFirstName("Vasya");
        customer.setLastName("Pypkin");
        customer.setEmail("pyplin@ukr.net");
        customer.setPhone("+380501112233");

        Users user = new Users();
        user.setId(1L);
        user.setUsername("vasya");
        user.setPassword("1234");

        customer.setUser(user);

        System.out.println(customer);

        Roles role1 = new Roles();
        role1.setId(1L);
        role1.setName("admin");

        Roles role2 = new Roles();
        role2.setId(2L);
        role2.setName("user");

        Set<Roles> roles = new HashSet<>();
        roles.add(role1);
        roles.add(role2);

        user.setRoles(roles);

        System.out.println(customer);
        System.out.println(user);


        Categories category1  = new Categories();
        category1.setId(1L);
        category1.setName("car");
        category1.setDescription("car description");
        category1.setImage("/static/car.jpg");

        Products seat2000 = new Products();
        seat2000.setId(1L);
        seat2000.setName("seat 2000");
        seat2000.setDescription("seat 2000 description");
        seat2000.setImage("/static/seat_2000.png");
        seat2000.setCategory(category1);
        seat2000.setPrice(new BigDecimal(4500000));

        System.out.println(seat2000);

        Products seat3000 = new Products();
        seat3000.setId(1L);
        seat3000.setName("seat 3000");
        seat3000.setDescription("seat 3000 description");
        seat3000.setImage("/static/seat_3000.png");
        seat3000.setCategory(category1);
        seat3000.setPrice(new BigDecimal(5500000));

        System.out.println(seat3000);

        List<Products> products = new ArrayList<>();
        products.add(seat2000);
        products.add(seat3000);

        category1.setProducts(products);

        Orders order = new Orders();
        order.setId(1L);
        order.setCustomer(customer);
        order.setDateCreated(new Date(2026,1,1));
        order.setDelivery("delivery");
        order.setPayment("payment");

        System.out.println(order);


        ProductsHasOrders productsHasOrders = new ProductsHasOrders();
        productsHasOrders.setId(1L);
        productsHasOrders.setOrder(order);
        productsHasOrders.setProduct(seat2000);
        productsHasOrders.setQuantity(Short.valueOf("1"));

        System.out.println(productsHasOrders);



    }

}
