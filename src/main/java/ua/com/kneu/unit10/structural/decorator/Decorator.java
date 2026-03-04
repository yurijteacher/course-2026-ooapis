package ua.com.kneu.unit10.structural.decorator;

public abstract class Decorator implements Component{

    private  Component component;

    public Decorator(Component component) {
        this.component = component;
    }

    public void setComponent(Component component) {
        this.component = component;
    }

    @Override
    public void draw() {
        component.draw();
        afterDraw();
    }

    public abstract void afterDraw();

}
