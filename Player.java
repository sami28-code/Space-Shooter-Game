
import java.awt.*;

public class Player extends GameObject {

    public Player(int x, int y) {
        super(x, y, 50, 50, 5);
    }

    public void moveLeft() {
        x -= speed;
    }

    public void moveRight() {
        x += speed;
    }

    public void draw(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillPolygon(
            new int[]{x + 25, x, x + 50},
            new int[]{y, y + 50, y + 50},
            3
        );
    }
}

