package Lab6.shapes;

import java.util.Random;
import java.awt.Graphics2D;
import java.awt.Color;

public class Ellipse extends Circle {
    protected int half_axis;

    public Ellipse(int maxX, int maxY, int x, int y) {
        super(x, y);
        radius = random.nextInt(51) + 30;
        half_axis = getRadius() + random.nextInt(61)+20;
        color = Color.GREEN;

        this.maxX = maxX;
        this.maxY = maxY;
        System.out.println("Создан новый объект-эллипс");
        System.out.println();
    }

    public int getHaxis() {
        return half_axis;
    }

    @Override
    public void show(Graphics2D g2) {
        g2.setColor(color);
        g2.drawOval(point1.getX()-half_axis, point1.getY()-radius, 2*half_axis, 2*radius);
    }
}
