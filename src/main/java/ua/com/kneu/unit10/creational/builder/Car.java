package ua.com.kneu.unit10.creational.builder;

public class Car {

    private String name;
    private SizeCar sizeCar;
    private RoadType roadType;
    private Transmission transmission;
    private Engine engine;

    public Car() {
    }

    public Car(String name, SizeCar sizeCar, RoadType roadType, Transmission transmission, Engine engine) {
        this.name = name;
        this.sizeCar = sizeCar;
        this.roadType = roadType;
        this.transmission = transmission;
        this.engine = engine;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public SizeCar getSizeCar() {
        return sizeCar;
    }

    public void setSizeCar(SizeCar sizeCar) {
        this.sizeCar = sizeCar;
    }

    public RoadType getRoadType() {
        return roadType;
    }

    public void setRoadType(RoadType roadType) {
        this.roadType = roadType;
    }

    public Transmission getTransmission() {
        return transmission;
    }

    public void setTransmission(Transmission transmission) {
        this.transmission = transmission;
    }

    public Engine getEngine() {
        return engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    @Override
    public String toString() {
        return "Car{" +
                "name='" + name + '\'' +
                ", sizeCar=" + sizeCar +
                ", roadType=" + roadType +
                ", transmission=" + transmission +
                ", engine=" + engine +
                '}';
    }
}
