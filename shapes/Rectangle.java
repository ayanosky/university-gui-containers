package Lab6.shapes;

import java.util.Random;
import java.awt.Graphics2D;
import java.awt.Color;

public class Rectangle extends Quadrangle {
    public Rectangle(int maxX, int maxY, int x1, int y1, int x2, int y2, int x3, int y3, int x4, int y4) {
        super(x1, y1);
        point2 = new Point(x2, y2);
        point3 = new Point(x3, y3);
        point4 = new Point(x4, y4);
        color = Color.YELLOW;

        this.maxX = maxX;
        this.maxY = maxY;
        System.out.println("Создан новый объект-прямоугольник");
        System.out.println();
    }
}

