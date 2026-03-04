package ua.com.kneu.unit10.behavioral.state;

public abstract class State {

    Player player;

    public State(Player player) {
        this.player = player;
    }
    public abstract String onLock();
    public abstract String onPlay();
    public abstract String onNext();
    public abstract String onPrevious();
}
