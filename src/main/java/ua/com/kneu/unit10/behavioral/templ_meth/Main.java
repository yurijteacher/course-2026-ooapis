package ua.com.kneu.unit10.behavioral.templ_meth;

public class Main{

    Game game;

    public Main(Game game) {
        this.game = game;
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public void active(){
        game.init();
        game.play();
        game.stop();
    }

    public static void main(String[] args) {

        Basketball basketball = new Basketball();
        Main main = new Main(basketball);
        main.active();


        Football football = new Football();
        main.setGame(football);
        main.active();



    }


}
