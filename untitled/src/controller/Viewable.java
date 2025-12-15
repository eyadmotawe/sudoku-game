package controller;

import exceptions.*;
import model.Catalog;
import model.DifficultyEnum;
import model.Game;

public interface Viewable
{
    Catalog getCatalog();
    Game getGame(DifficultyEnum level) throws NotFoundException;
    void driveGames(String sourceGame) throws SolutionInvalidException;

    int[] solveGame(Game game) throws InvalidGame;
    void logUserAction(String userAction) throws IOException;
}