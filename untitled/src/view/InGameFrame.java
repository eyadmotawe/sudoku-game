package view;

import model.Game;

import javax.swing.*;

public class InGameFrame extends JFrame {
    public InGameFrame(Game game) {
        setTitle("InGame");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);

    }
}
