package Lab6.containers;

import Lab6.shapes.Figure;
import Lab6.shapes.Circle;
import Lab6.shapes.Ellipse;
import Lab6.shapes.Quadrangle;
import Lab6.shapes.Rectangle;
import Lab6.shapes.Rhomb;
import Lab6.shapes.Trapezoid;
import java.util.Random;
import java.awt.Graphics2D;

public class ArrayContainer {
    private Figure[] array;
    private int size, capacity;
    private int maxX, maxY;
    private boolean isVisible = true;

    public ArrayContainer(int maxX, int maxY) {
        this.maxX = maxX;
        this.maxY = maxY;
        array = new Figure[2];
        size = 0;
        capacity = 2;
        System.out.println("Создан контейнер на базе массива");
    }

    public void addFigure(Figure figure) {
        if (size == capacity) {
            resize();
        }
        array[size] = figure;
        size++;
    }

    private void resize() {
        capacity *= 2;
        Figure[] newArray = new Figure[capacity];
        System.arraycopy(array, 0, newArray, 0, size);
        array = newArray;
    }

    public void showFigures(Graphics2D g2) {
        if (size != 0 && isVisible) {
            for (int i = 0; i < size; i++) {
                array[i].show(g2);
            }
        }
    }

    public void iterate(String action) {
        switch (action) {
            case "move":
                for (int i = 0; i < size; i++) {
                    Random random = new Random();
                    int dx = random.nextInt(61)-30, dy = random.nextInt(61)-30;
                    int x, y;

                    if (array[i].getClass() == Circle.class) {
                        x = Math.max(((Circle) array[i]).getRadius(), Math.min(maxX - ((Circle) array[i]).getRadius(), ((Circle) array[i]).getPoint1().getX() + dx));
                        y = Math.max(((Circle) array[i]).getRadius(), Math.min(maxY - ((Circle) array[i]).getRadius(), ((Circle) array[i]).getPoint1().getY() + dy));
                        array[i].move(x, y);
                    }
                    if (array[i].getClass() == Ellipse.class) {
                        x = Math.max(((Ellipse) array[i]).getHaxis(), Math.min(maxX - ((Ellipse) array[i]).getHaxis(), ((Ellipse) array[i]).getPoint1().getX() + dx));
                        y = Math.max(((Ellipse) array[i]).getRadius(), Math.min(maxY - ((Ellipse) array[i]).getRadius(), ((Ellipse) array[i]).getPoint1().getY() + dy));
                        array[i].move(x, y);
                    }
                    if (array[i].getClass() == Quadrangle.class) {
                        int diff_x13 = ((Quadrangle) array[i]).getPoint3().getX() - ((Quadrangle) array[i]).getPoint1().getX();
                        int diff_x14 = ((Quadrangle) array[i]).getPoint1().getX() - ((Quadrangle) array[i]).getPoint4().getX();
                        int diff_x23 = ((Quadrangle) array[i]).getPoint3().getX() - ((Quadrangle) array[i]).getPoint2().getX();
                        int diff_x34 = ((Quadrangle) array[i]).getPoint3().getX() - ((Quadrangle) array[i]).getPoint4().getX();
                        int diff_x42 = ((Quadrangle) array[i]).getPoint2().getX() - ((Quadrangle) array[i]).getPoint4().getX();

                        int diff_y13 = ((Quadrangle) array[i]).getPoint3().getY() - ((Quadrangle) array[i]).getPoint1().getY();
                        int diff_y12 = ((Quadrangle) array[i]).getPoint2().getY() - ((Quadrangle) array[i]).getPoint1().getY();
                        int diff_y23 = ((Quadrangle) array[i]).getPoint3().getY() - ((Quadrangle) array[i]).getPoint2().getY();
                        int diff_y14 = ((Quadrangle) array[i]).getPoint4().getY() - ((Quadrangle) array[i]).getPoint1().getY();
                        int diff_y43 = ((Quadrangle) array[i]).getPoint3().getY() - ((Quadrangle) array[i]).getPoint4().getY();

                        ((Quadrangle) array[i]).getPoint2().setX(Math.max(1+diff_x42, Math.min(maxX-1-diff_x23, ((Quadrangle) array[i]).getPoint2().getX() + dx)));
                        ((Quadrangle) array[i]).getPoint3().setX(Math.max(1+diff_x34, Math.min(maxX-1, ((Quadrangle) array[i]).getPoint3().getX() + dx)));
                        ((Quadrangle) array[i]).getPoint4().setX(Math.max(1, Math.min(maxX-1-diff_x34, ((Quadrangle) array[i]).getPoint4().getX() + dx)));

                        ((Quadrangle) array[i]).getPoint2().setY(Math.max(1+diff_y12, Math.min(maxY-1-diff_y23, ((Quadrangle) array[i]).getPoint2().getY() + dy)));
                        ((Quadrangle) array[i]).getPoint3().setY(Math.max(1+diff_y13, Math.min(maxY-1, ((Quadrangle) array[i]).getPoint3().getY() + dy)));
                        ((Quadrangle) array[i]).getPoint4().setY(Math.max(1+diff_y14, Math.min(maxY-1-diff_y43, ((Quadrangle) array[i]).getPoint4().getY() + dy)));

                        x = Math.max(1+diff_x14, Math.min(maxX-1-diff_x13, ((Quadrangle) array[i]).getPoint1().getX() + dx));
                        y = Math.max(1, Math.min(maxY-1-diff_y13, ((Quadrangle) array[i]).getPoint1().getY() + dy));
                        array[i].move(x, y);
                    }
                    if (array[i].getClass() == Rectangle.class) {
                        int width = ((Rectangle) array[i]).getPoint2().getX() - ((Rectangle) array[i]).getPoint1().getX();
                        int height = ((Rectangle) array[i]).getPoint4().getY() - ((Rectangle) array[i]).getPoint1().getY();

                        ((Rectangle) array[i]).getPoint2().setX(Math.max(1+width, Math.min(maxX-1, ((Rectangle) array[i]).getPoint2().getX() + dx)));
                        ((Rectangle) array[i]).getPoint3().setX(Math.max(1+width, Math.min(maxX-1, ((Rectangle) array[i]).getPoint3().getX() + dx)));
                        ((Rectangle) array[i]).getPoint4().setX(Math.max(1, Math.min(maxX-1-width, ((Rectangle) array[i]).getPoint4().getX() + dx)));
                        
                        ((Rectangle) array[i]).getPoint2().setY(Math.max(1, Math.min(maxY-1-height, ((Rectangle) array[i]).getPoint2().getY() + dy)));
                        ((Rectangle) array[i]).getPoint3().setY(Math.max(1+height, Math.min(maxY-1, ((Rectangle) array[i]).getPoint3().getY() + dy)));
                        ((Rectangle) array[i]).getPoint4().setY(Math.max(1+height, Math.min(maxY-1, ((Rectangle) array[i]).getPoint4().getY() + dy)));

                        x = Math.max(1, Math.min(maxX-1-width, ((Rectangle) array[i]).getPoint1().getX() + dx));
                        y = Math.max(1, Math.min(maxY-1-height, ((Rectangle) array[i]).getPoint1().getY() + dy));
                        array[i].move(x, y);
                    }
                    if (array[i].getClass() == Rhomb.class) {
                        int dh1 = ((Rhomb) array[i]).getPoint2().getX() - ((Rhomb) array[i]).getPoint1().getX();
                        int dh2 = ((Rhomb) array[i]).getPoint1().getY() - ((Rhomb) array[i]).getPoint2().getY();

                        ((Rhomb) array[i]).getPoint2().setX(Math.max(1+dh1, Math.min(maxX-1-dh1, ((Rhomb) array[i]).getPoint2().getX() + dx)));
                        ((Rhomb) array[i]).getPoint3().setX(Math.max(1+dh1*2, Math.min(maxX-1, ((Rhomb) array[i]).getPoint3().getX() + dx)));
                        ((Rhomb) array[i]).getPoint4().setX(Math.max(1+dh1, Math.min(maxX-1-dh1, ((Rhomb) array[i]).getPoint4().getX() + dx)));
                        
                        ((Rhomb) array[i]).getPoint2().setY(Math.max(1, Math.min(maxY-1-dh2*2, ((Rhomb) array[i]).getPoint2().getY() + dy)));
                        ((Rhomb) array[i]).getPoint3().setY(Math.max(1+dh2, Math.min(maxY-1-dh2, ((Rhomb) array[i]).getPoint3().getY() + dy)));
                        ((Rhomb) array[i]).getPoint4().setY(Math.max(1+dh2*2, Math.min(maxY-1, ((Rhomb) array[i]).getPoint4().getY() + dy)));

                        x = Math.max(1, Math.min(maxX-1-dh1*2, ((Rhomb) array[i]).getPoint1().getX() + dx));
                        y = Math.max(1+dh2, Math.min(maxY-1-dh2, ((Rhomb) array[i]).getPoint1().getY() + dy));
                        array[i].move(x, y);
                    }
                    if (array[i].getClass() == Trapezoid.class) {
                        int diff_x14 = ((Trapezoid) array[i]).getPoint4().getX() - ((Trapezoid) array[i]).getPoint1().getX();
                        int diff_x12 = ((Trapezoid) array[i]).getPoint2().getX() - ((Trapezoid) array[i]).getPoint1().getX();
                        int diff_x24 = ((Trapezoid) array[i]).getPoint4().getX() - ((Trapezoid) array[i]).getPoint2().getX();
                        int diff_x13 = ((Trapezoid) array[i]).getPoint3().getX() - ((Trapezoid) array[i]).getPoint1().getX();
                        int diff_x34 = ((Trapezoid) array[i]).getPoint4().getX() - ((Trapezoid) array[i]).getPoint3().getX();
            
                        int diff_y = ((Trapezoid) array[i]).getPoint1().getY() - ((Trapezoid) array[i]).getPoint2().getY();
            
                        ((Trapezoid) array[i]).getPoint2().setX(Math.max(1+diff_x12, Math.min(maxX-1-diff_x24, ((Trapezoid) array[i]).getPoint2().getX() + dx)));
                        ((Trapezoid) array[i]).getPoint3().setX(Math.max(1+diff_x13, Math.min(maxX-1-diff_x34, ((Trapezoid) array[i]).getPoint3().getX() + dx)));
                        ((Trapezoid) array[i]).getPoint4().setX(Math.max(1+diff_x14, Math.min(maxX-1, ((Trapezoid) array[i]).getPoint4().getX() + dx)));
                        
                        ((Trapezoid) array[i]).getPoint2().setY(Math.max(1, Math.min(maxY-1-diff_y, ((Trapezoid) array[i]).getPoint2().getY() + dy)));
                        ((Trapezoid) array[i]).getPoint3().setY(Math.max(1, Math.min(maxY-1-diff_y, ((Trapezoid) array[i]).getPoint3().getY() + dy)));
                        ((Trapezoid) array[i]).getPoint4().setY(Math.max(1+diff_y, Math.min(maxY-1, ((Trapezoid) array[i]).getPoint4().getY() + dy)));

                        x = Math.max(1, Math.min(maxX-1-diff_x14, ((Trapezoid) array[i]).getPoint1().getX() + dx));
                        y = Math.max(1+diff_y, Math.min(maxY-1, ((Trapezoid) array[i]).getPoint1().getY() + dy));
                        array[i].move(x, y);
                    }
                }
                break;
            case "destroy":
                for (int i = 0; i < size; i++) {
                    array[i] = null;
                }
                break;
            case "changeVisibility":
                if (isVisible) {
                    isVisible = false;
                } else {
                    isVisible = true;
                }
                break;
            case "resizeCircles":
                for (int i = 0; i < size; i++) {
                    if (array[i] instanceof Circle) {
                        ((Circle) array[i]).changeRadius();
                    }
                }
                break;
        }
    }
}
