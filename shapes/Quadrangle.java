package Lab6.shapes;

import java.util.Random;
import java.awt.Graphics2D;
import java.awt.Color;
import java.awt.BasicStroke;

public class Quadrangle extends Figure {
    protected Point point2, point3, point4;
    protected Color color;
    protected int maxX, maxY;
    protected Random random = new Random();

    public Quadrangle(int maxX, int maxY, int x1, int y1, int x2, int y2, int x3, int y3, int x4, int y4) {
        super(x1, y1);
        point2 = new Point(x2, y2);
        point3 = new Point(x3, y3);
        point4 = new Point(x4, y4);
        color = new Color(255, 0, 127);

        this.maxX = maxX;
        this.maxY = maxY;
        System.out.println("Создан новый объект-четырёхугольник");
        System.out.println();
    }

    public Quadrangle(int x, int y) {
        super(x, y);
    }

    public Point getPoint1() {
        return point1;
    }

    public Point getPoint2() {
        return point2;
    }

    public Point getPoint3() {
        return point3;
    }

    public Point getPoint4() {
        return point4;
    }

    @Override
    public void show(Graphics2D g2) {
        g2.setColor(color);
        g2.drawLine(point1.getX(), point1.getY(), point2.getX(), point2.getY());
        g2.drawLine(point2.getX(), point2.getY(), point3.getX(), point3.getY());
        g2.drawLine(point3.getX(), point3.getY(), point4.getX(), point4.getY());
        g2.drawLine(point4.getX(), point4.getY(), point1.getX(), point1.getY());
    }
}
