package ua.com.kneu.unit9.association.one_to_one;

public class Main
{

    static void main() {

        User user = new User();
        user.setUsername("admin");
        user.setPassword("1234");

        Customer customer = new Customer();
        customer.setUser(user);

        System.out.println(customer);


    }
}
