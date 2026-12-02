
import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {private static final long serialVersionUID = 1L;

    Player player;
    Enemy enemy;

    public GamePanel() {

        player = new Player(225, 480);
        enemy = new Enemy(225, 50);

        setPreferredSize(new Dimension(500, 600));
        setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        player.draw(g);
        enemy.draw(g);
    }
}
