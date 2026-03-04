package ua.com.kneu.unit10.creational.prototype;

public class Robot implements Copyable {

    private String name = "Robot";
    private String model = "T1000";

    public Robot() {}

    public Robot(String name, String model) {
        this.name = name;
        this.model = model;
    }

    @Override
    public Object copy(String name, String model) {
        return new Robot(name, model);
    }

    @Override
    public String toString() {
        return "Robot{" +
                "name='" + name + '\'' +
                ", model='" + model + '\'' +
                '}';
    }
}
