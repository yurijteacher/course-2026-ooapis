package ua.com.kneu.unit10.structural.composite;

import java.util.ArrayList;
import java.util.List;

public class RobotComposite implements Component{

    List<Component> component = new ArrayList<>();

    public void addComponent(Component component) {
        this.component.add(component);
    }

    public void removeComponent(Component component) {
        this.component.remove(component);
    }


    @Override
    public void active() {
        for (Component component : component) {
            component.active();
        }
    }
}
