package game;

import javax.swing.JFrame;
import javax.swing.*;

public class Main {
    public static void main(String[] args){

        //JFrame Stuffs
        JFrame window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setTitle("2D Demo");

        GamePanel gamePanel;
        gamePanel = new GamePanel();
        window.add(gamePanel);

        window.pack();

        window.setLocationRelativeTo(null);
        window.setVisible(true);

        gamePanel.startGameThread();


    }
}
