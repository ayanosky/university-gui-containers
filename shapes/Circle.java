package Lab6.shapes;

import java.util.Random;
import java.awt.Graphics2D;
import java.awt.Color;

public class Circle extends Figure {
    protected int radius;
    protected int maxX, maxY;
    protected Color color;
    protected Random random = new Random();

    public Circle(int maxX, int maxY, int x, int y) {
        super(x, y);
        radius = random.nextInt(51) + 30;
        color = Color.BLUE;

        this.maxX = maxX;
        this.maxY = maxY;
        System.out.println("Создан новый объект-окружность");
        System.out.println();
    }

    public Circle(int x, int y) {
        super(x, y);
    }

    public Point getPoint1() {
        return point1;
    }

    public int getRadius() {
        return radius;
    }

    @Override
    public void show(Graphics2D g2) {
        g2.setColor(color);
        g2.drawOval(point1.getX()-radius, point1.getY()-radius, 2*radius, 2*radius);
    }
    
    public void changeRadius() {
        int r = random.nextInt(51) + 10;
        if (point1.getX()-r>0 && point1.getX()+r<maxX && point1.getY()-r>0 && point1.getY()+r<maxY) {
            radius = r;
        }
    }
}
