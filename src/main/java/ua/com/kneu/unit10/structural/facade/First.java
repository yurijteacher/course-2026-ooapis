package ua.com.kneu.unit10.structural.facade;

public class First {

    public void printHelloWorld() {
//        Hello hello = new Hello();
//        World world = new World();
//        hello.printHello();
//        world.printWorld();

        new Facade().print();
    }

}
