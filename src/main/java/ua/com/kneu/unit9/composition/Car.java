package ua.com.kneu.unit9.composition;

public class Car {

    private Long id;
    private String name;

    private Engine engine = new Engine(1L, "BMW 2000", 2000);

    public Engine getEngine() {
        return engine;
    }

    //    public void setEngine(Engine engine) {
    //        this.engine = engine;
    //    }

    public Car() {
    }

    public Car(Long id, String name) {
        this.id = id;
        this.name = name;
    }

//    public Car(Long id, String name, Engine engine) {
//        this.id = id;
//        this.name = name;
//        this.engine = engine;
//    }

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



    @Override
    public String toString() {
        return "Car{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", engine=" + engine +
                '}';
    }
}
