
import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        JFrame window = new JFrame("Space Shooter");

        GamePanel gamePanel = new GamePanel();

        window.add(gamePanel);

        window.pack();

        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        window.setLocationRelativeTo(null);

        window.setResizable(false);

        window.setVisible(true);
    }
}

