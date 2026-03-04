package ua.com.kneu.unit10.structural.decorator;

public class ColorDecorator extends Decorator {


    public ColorDecorator(Component component) {
        super(component);
    }

    @Override
    public void afterDraw() {
        System.out.println("Color");
    }
}
