package ua.com.kneu.unit10.creational.builder;

public class Main {

    public static void main(String[] args) {

        Car car = new BuilderCar()
                .setEngine(Engine.l4000)
                .setTransmission(Transmission.manual)
                .setRoadType(RoadType.sport)
                .build();

        System.out.println(car);

        Car car1 = new BuilderCar().build();
        System.out.println(car1);
    }

}
