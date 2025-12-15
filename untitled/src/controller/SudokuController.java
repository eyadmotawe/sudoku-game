package controller;

import exceptions.IOException;
import exceptions.InvalidGame;
import exceptions.NotFoundException;
import exceptions.SolutionInvalidException;
import model.Catalog;
import model.DifficultyEnum;
import model.Game;
import util.*;
public class SudokuController implements Viewable {

    private static SudokuController instance;
    private SudokuController()
    {

    }
    public static SudokuController getInstance() {
        if (instance == null) {
            instance = new SudokuController();
        }
        return instance;
    }

    @Override
    public Catalog getCatalog() {
        return Catalog.getInstance();
    }

    @Override
    public Game getGame(DifficultyEnum level) throws NotFoundException {
        String difficulty = level.toString();
        String filePath = "E:\\Programming2\\try\\sudoku-game\\untitled\\src\\storage\\" + difficulty + ".txt";
        int[][] arr = Loader.getInstance().loadBoard(filePath);
        return new Game(arr);
    }

    @Override
    public void driveGames(String sourceGame) throws SolutionInvalidException {
        GameGenerator generator = GameGenerator.getInstance();
        Game game = new Game(Loader.getInstance().loadBoard(sourceGame));
        generator.generate(game);
    }

    @Override
    public int[] solveGame(Game game) throws InvalidGame {
        return new int[0];
    }

    @Override
    public void logUserAction(String userAction) throws IOException {

    }
}
