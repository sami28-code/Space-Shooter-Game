
import java.awt.Color;
import java.awt.Graphics;

public class Bullet extends GameObject {

    public Bullet(int x, int y) {
        super(x, y, 5, 12, 7);
    }

    public void move() {
        y -= speed;
    }

    public void draw(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(x, y, width, height);
    }
}

