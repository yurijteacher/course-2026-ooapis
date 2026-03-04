package ua.com.kneu.unit10.behavioral.templ_meth;

public class Basketball implements Game{
    @Override
    public void init() {
        System.out.println("Basketball init");
    }

    @Override
    public void play() {
        System.out.println("Basketball play");
    }

    @Override
    public void stop() {
        System.out.println("Basketball stop");
    }
}
