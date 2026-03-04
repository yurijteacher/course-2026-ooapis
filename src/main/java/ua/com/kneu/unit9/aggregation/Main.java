package ua.com.kneu.unit9.aggregation;

public class Main {

    static void main() {

        Engine engine = new Engine(1L, "Seat2000sw", 2000);

        Car car = new Car(1L, "SEAT 2000", engine);
        System.out.println(car);

        Engine engine2 = new Engine(2L, "Seat3000", 3000);


        Engine engine3 = car.getEngine();

        car.setEngine(engine2);
        System.out.println(car);




    }

}
