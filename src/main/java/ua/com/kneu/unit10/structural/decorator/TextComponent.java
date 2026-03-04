package ua.com.kneu.unit10.structural.decorator;

public class TextComponent implements Component{
    @Override
    public void draw() {
        System.out.println("Text text text");
    }
}
