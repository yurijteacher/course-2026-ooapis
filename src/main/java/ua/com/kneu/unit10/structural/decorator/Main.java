package ua.com.kneu.unit10.structural.decorator;

public class Main {

    public static void main(String[] args) {

        Component component = new ColorDecorator(new PanelDecorator(new ColorDecorator(new TextComponent())));
        component.draw();

    }

}
