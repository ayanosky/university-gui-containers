package Lab6.shapes;

import java.awt.Graphics2D;

public abstract class Figure {
    protected Point point1;
    
    protected Figure(int x, int y) {
        point1 = new Point(x, y);

        System.out.println("Проинициализированы координаты базовой точки");
    }

    public abstract void show(Graphics2D g2);

    public void move(int newx, int newy) {
        point1.setX(newx);
        point1.setY(newy);
    };
}
