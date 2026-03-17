package ua.com.kneu.unit11;

import ua.com.kneu.unit11.configuration.ConnectionToDB;
import ua.com.kneu.unit11.entity.Category;
import ua.com.kneu.unit11.entity.Clients;
import ua.com.kneu.unit11.entity.Product;
import ua.com.kneu.unit11.repository.CategoryRepository;
import ua.com.kneu.unit11.repository.ClientRepository;
import ua.com.kneu.unit11.repository.ProductRepository;

import java.util.List;

public class Main {

    static void main() {
        new ConnectionToDB().getConnection();

        Category category = new Category();
        category.setName("apple2");
        category.setDescription("apple2 description");
        category.setImage("/apple2.jpg");

        CategoryRepository categoryRepository = new CategoryRepository();
//        categoryRepository.save(category);


        List<Category> categories = categoryRepository.getAll();

        for (Category c : categories) {
            System.out.println(c);
        }

        ProductRepository productRepository = new ProductRepository();

        Product product = new Product();
        product.setName("apple2");
        product.setDescription("apple2 description");
        product.setImage("/apple2.jpg");
        product.setPrice(2500.50);

        Category category1 = categoryRepository.getById(1L);
        product.setCategory(category1);

//        productRepository.save(product);

        List<Product> products = productRepository.getAll();

        for (Product p : products) {
            System.out.println(p);
        }

        Clients client = new Clients();
        client.setUsername("Iva");
        client.setPassword("12345");

        ClientRepository clientRepository = new ClientRepository();
//        clientRepository.save(client);

        List<Clients> clients = clientRepository.getAll();

        for (Clients c : clients) {
            System.out.println(c);
        }


    }

}
