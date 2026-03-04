package ua.com.kneu.unit10.behavioral.templ_meth;

public class Football implements Game {
    @Override
    public void init() {
        System.out.println("Football init");
    }

    @Override
    public void play() {
        System.out.println("Football play");
    }

    @Override
    public void stop() {
        System.out.println("Football stop");
    }
}
