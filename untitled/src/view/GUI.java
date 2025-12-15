package view;

import javax.swing.*;
import controller.SudokuController;
import exceptions.SolutionInvalidException;
import exceptions.NotFoundException;
import model.*;
import java.io.IOException;

public class GUI extends JFrame {
    SudokuController controller = SudokuController.getInstance();

    public GUI() {
        init();
    }

    private void init() {
        Catalog catalog = controller.getCatalog();

        if (catalog.current) {
            int choice = JOptionPane.showConfirmDialog(null,
                    "Unfinished game found. Continue?", "Resume", JOptionPane.YES_NO_OPTION);

            if (choice == JOptionPane.YES_OPTION) {
                try {
                    Game game = controller.getGame(DifficultyEnum.INCOMPLETE);
                    new InGameFrame(game);
                    return;
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Error loading game.");
                }
            }
        }

        if (catalog.allModesExist) {
            promptForDifficultyAndStart();
        }
        else {
            handleNewGameGeneration();
        }
    }

    private void handleNewGameGeneration() {
        boolean generated = false;
        while (!generated) {
            String path = JOptionPane.showInputDialog(null, "Enter path for solved Sudoku board:");
            if (path == null) System.exit(0);

            try {
                controller.driveGames(path);
                generated = true;
                promptForDifficultyAndStart();

            } catch (SolutionInvalidException e) {
                JOptionPane.showMessageDialog(null, "Provided solution invalid. Try again.");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error reading file: " + e.getMessage());
            }
        }
    }

    private void promptForDifficultyAndStart() {
        String[] options = {"Easy", "Medium", "Hard"};
        int response = JOptionPane.showOptionDialog(null, "Choose Difficulty", "New Game",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                null, options, options[0]);

        DifficultyEnum selectedDiff = null;
        if (response == 0) selectedDiff = DifficultyEnum.EASY;
        else if (response == 1) selectedDiff = DifficultyEnum.MEDIUM;
        else if (response == 2) selectedDiff = DifficultyEnum.HARD;
        else System.exit(0);

        try {
            Game game = controller.getGame(selectedDiff);
            new InGameFrame(game);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error starting game.");
        }
    }
}
