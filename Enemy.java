

import java.awt.*;

public class Enemy extends GameObject {

    public Enemy(int x, int y) {
        super(x, y, 40, 40, 2);
    }

    public void moveDown() {
        y += speed;
    }

    public void draw(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(x, y, width, height);
    }
}
