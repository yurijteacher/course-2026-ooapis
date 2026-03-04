package ua.com.kneu.unit10.creational.builder;

public class BuilderCar {

    private String name = "Seat";
    private SizeCar sizeCar = SizeCar.s3000;
    private RoadType roadType = RoadType.city;
    private Transmission transmission = Transmission.automatic;
    private Engine engine = Engine.l2500;


    public BuilderCar setName(String name) {
        this.name = name;
        return this;
    }

    public BuilderCar setSizeCar(SizeCar sizeCar) {
        this.sizeCar = sizeCar;
        return this;
    }

    public BuilderCar setRoadType(RoadType roadType) {
        this.roadType = roadType;
        return this;
    }

    public BuilderCar setTransmission(Transmission transmission) {
        this.transmission = transmission;
        return this;
    }

    public BuilderCar setEngine(Engine engine) {
        this.engine = engine;
        return this;
    }


    public Car build() {
        return new Car(name, sizeCar, roadType, transmission, engine);
    }

}
