package util;

import model.Game;

public class GameGenerator {

    private static GameGenerator instance;
    private GameGenerator() {

    }
    public static GameGenerator getInstance() {
        if (instance == null) {
            instance = new GameGenerator();
        }
        return instance;
    }
    public void generate(Game game) {

    }
}
