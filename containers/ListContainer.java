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

public class ListContainer {
    private Node head;
    private int maxX, maxY;
    private boolean isVisible = true;

    private class Node {
        private Figure figure;
        private Node next;

        public Node(Figure figure) {
            this.figure = figure;
            next = null;
        }
    }

    public ListContainer(int maxX, int maxY) {
        this.maxX = maxX;
        this.maxY = maxY;
        head = null;
        System.out.println("Создан контейнер на базе списка"); 
    }

    public void addFigure(Figure figure) {
        Node newNode = new Node(figure);
        if (head == null) {
            head = newNode;
        } 
        else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    public void showFigures(Graphics2D g2) {
        Node current = head;
        while (current != null && isVisible) {
            current.figure.show(g2);
            current = current.next;
        }
    }

    public void iterate(String action) {
        Node current = head;
        switch (action) {
            case "move":
                while (current != null) {
                    Random random = new Random();
                    int dx = random.nextInt(61)-30, dy = random.nextInt(61)-30;
                    int x, y;

                    if (current.figure.getClass() == Circle.class) {
                        x = Math.max(((Circle) current.figure).getRadius(), Math.min(maxX - ((Circle) current.figure).getRadius(), ((Circle) current.figure).getPoint1().getX() + dx));
                        y = Math.max(((Circle) current.figure).getRadius(), Math.min(maxY - ((Circle) current.figure).getRadius(), ((Circle) current.figure).getPoint1().getY() + dy));
                        current.figure.move(x, y);
                    }
                    if (current.figure.getClass() == Ellipse.class) {
                        x = Math.max(((Ellipse) current.figure).getHaxis(), Math.min(maxX - ((Ellipse) current.figure).getHaxis(), ((Ellipse) current.figure).getPoint1().getX() + dx));
                        y = Math.max(((Ellipse) current.figure).getRadius(), Math.min(maxY - ((Ellipse) current.figure).getRadius(), ((Ellipse) current.figure).getPoint1().getY() + dy));
                        current.figure.move(x, y);
                    }
                    if (current.figure.getClass() == Quadrangle.class) {
                        int diff_x13 = ((Quadrangle) current.figure).getPoint3().getX() - ((Quadrangle) current.figure).getPoint1().getX();
                        int diff_x14 = ((Quadrangle) current.figure).getPoint1().getX() - ((Quadrangle) current.figure).getPoint4().getX();
                        int diff_x23 = ((Quadrangle) current.figure).getPoint3().getX() - ((Quadrangle) current.figure).getPoint2().getX();
                        int diff_x34 = ((Quadrangle) current.figure).getPoint3().getX() - ((Quadrangle) current.figure).getPoint4().getX();
                        int diff_x42 = ((Quadrangle) current.figure).getPoint2().getX() - ((Quadrangle) current.figure).getPoint4().getX();

                        int diff_y13 = ((Quadrangle) current.figure).getPoint3().getY() - ((Quadrangle) current.figure).getPoint1().getY();
                        int diff_y12 = ((Quadrangle) current.figure).getPoint2().getY() - ((Quadrangle) current.figure).getPoint1().getY();
                        int diff_y23 = ((Quadrangle) current.figure).getPoint3().getY() - ((Quadrangle) current.figure).getPoint2().getY();
                        int diff_y14 = ((Quadrangle) current.figure).getPoint4().getY() - ((Quadrangle) current.figure).getPoint1().getY();
                        int diff_y43 = ((Quadrangle) current.figure).getPoint3().getY() - ((Quadrangle) current.figure).getPoint4().getY();

                        ((Quadrangle) current.figure).getPoint2().setX(Math.max(1+diff_x42, Math.min(maxX-1-diff_x23, ((Quadrangle) current.figure).getPoint2().getX() + dx)));
                        ((Quadrangle) current.figure).getPoint3().setX(Math.max(1+diff_x34, Math.min(maxX-1, ((Quadrangle) current.figure).getPoint3().getX() + dx)));
                        ((Quadrangle) current.figure).getPoint4().setX(Math.max(1, Math.min(maxX-1-diff_x34, ((Quadrangle) current.figure).getPoint4().getX() + dx)));

                        ((Quadrangle) current.figure).getPoint2().setY(Math.max(1+diff_y12, Math.min(maxY-1-diff_y23, ((Quadrangle) current.figure).getPoint2().getY() + dy)));
                        ((Quadrangle) current.figure).getPoint3().setY(Math.max(1+diff_y13, Math.min(maxY-1, ((Quadrangle) current.figure).getPoint3().getY() + dy)));
                        ((Quadrangle) current.figure).getPoint4().setY(Math.max(1+diff_y14, Math.min(maxY-1-diff_y43, ((Quadrangle) current.figure).getPoint4().getY() + dy)));
                        
                        x = Math.max(1+diff_x14, Math.min(maxX-1-diff_x13, ((Quadrangle) current.figure).getPoint1().getX() + dx));
                        y = Math.max(1, Math.min(maxY-1-diff_y13, ((Quadrangle) current.figure).getPoint1().getY() + dy));
                        current.figure.move(x, y);
                    }
                    if (current.figure.getClass() == Rectangle.class) {
                        int width = ((Rectangle) current.figure).getPoint2().getX() - ((Rectangle) current.figure).getPoint1().getX();
                        int height = ((Rectangle) current.figure).getPoint4().getY() - ((Rectangle) current.figure).getPoint1().getY();

                        ((Rectangle) current.figure).getPoint2().setX(Math.max(1+width, Math.min(maxX-1, ((Rectangle) current.figure).getPoint2().getX() + dx)));
                        ((Rectangle) current.figure).getPoint3().setX(Math.max(1+width, Math.min(maxX-1, ((Rectangle) current.figure).getPoint3().getX() + dx)));
                        ((Rectangle) current.figure).getPoint4().setX(Math.max(1, Math.min(maxX-1-width, ((Rectangle) current.figure).getPoint4().getX() + dx)));
                        
                        ((Rectangle) current.figure).getPoint2().setY(Math.max(1, Math.min(maxY-1-height, ((Rectangle) current.figure).getPoint2().getY() + dy)));
                        ((Rectangle) current.figure).getPoint3().setY(Math.max(1+height, Math.min(maxY-1, ((Rectangle) current.figure).getPoint3().getY() + dy)));
                        ((Rectangle) current.figure).getPoint4().setY(Math.max(1+height, Math.min(maxY-1, ((Rectangle) current.figure).getPoint4().getY() + dy)));
                        
                        x = Math.max(1, Math.min(maxX-1-width, ((Rectangle) current.figure).getPoint1().getX() + dx));
                        y = Math.max(1, Math.min(maxY-1-height, ((Rectangle) current.figure).getPoint1().getY() + dy));
                        current.figure.move(x, y);
                    }
                    if (current.figure.getClass() == Rhomb.class) {
                        int dh1 = ((Rhomb) current.figure).getPoint2().getX() - ((Rhomb) current.figure).getPoint1().getX();
                        int dh2 = ((Rhomb) current.figure).getPoint1().getY() - ((Rhomb) current.figure).getPoint2().getY();

                        ((Rhomb) current.figure).getPoint2().setX(Math.max(1+dh1, Math.min(maxX-1-dh1, ((Rhomb) current.figure).getPoint2().getX() + dx)));
                        ((Rhomb) current.figure).getPoint3().setX(Math.max(1+dh1*2, Math.min(maxX-1, ((Rhomb) current.figure).getPoint3().getX() + dx)));
                        ((Rhomb) current.figure).getPoint4().setX(Math.max(1+dh1, Math.min(maxX-1-dh1, ((Rhomb) current.figure).getPoint4().getX() + dx)));
                        
                        ((Rhomb) current.figure).getPoint2().setY(Math.max(1, Math.min(maxY-1-dh2*2, ((Rhomb) current.figure).getPoint2().getY() + dy)));
                        ((Rhomb) current.figure).getPoint3().setY(Math.max(1+dh2, Math.min(maxY-1-dh2, ((Rhomb) current.figure).getPoint3().getY() + dy)));
                        ((Rhomb) current.figure).getPoint4().setY(Math.max(1+dh2*2, Math.min(maxY-1, ((Rhomb) current.figure).getPoint4().getY() + dy)));
                        
                        x = Math.max(1, Math.min(maxX-1-dh1*2, ((Rhomb) current.figure).getPoint1().getX() + dx));
                        y = Math.max(1+dh2, Math.min(maxY-1-dh2, ((Rhomb) current.figure).getPoint1().getY() + dy));
                        current.figure.move(x, y);
                    }
                    if (current.figure.getClass() == Trapezoid.class) {
                        int diff_x14 = ((Trapezoid) current.figure).getPoint4().getX() - ((Trapezoid) current.figure).getPoint1().getX();
                        int diff_x12 = ((Trapezoid) current.figure).getPoint2().getX() - ((Trapezoid) current.figure).getPoint1().getX();
                        int diff_x24 = ((Trapezoid) current.figure).getPoint4().getX() - ((Trapezoid) current.figure).getPoint2().getX();
                        int diff_x13 = ((Trapezoid) current.figure).getPoint3().getX() - ((Trapezoid) current.figure).getPoint1().getX();
                        int diff_x34 = ((Trapezoid) current.figure).getPoint4().getX() - ((Trapezoid) current.figure).getPoint3().getX();
            
                        int diff_y = ((Trapezoid) current.figure).getPoint1().getY() - ((Trapezoid) current.figure).getPoint2().getY();
            
                        ((Trapezoid) current.figure).getPoint2().setX(Math.max(1+diff_x12, Math.min(maxX-1-diff_x24, ((Trapezoid) current.figure).getPoint2().getX() + dx)));
                        ((Trapezoid) current.figure).getPoint3().setX(Math.max(1+diff_x13, Math.min(maxX-1-diff_x34, ((Trapezoid) current.figure).getPoint3().getX() + dx)));
                        ((Trapezoid) current.figure).getPoint4().setX(Math.max(1+diff_x14, Math.min(maxX-1, ((Trapezoid) current.figure).getPoint4().getX() + dx)));
                        
                        ((Trapezoid) current.figure).getPoint2().setY(Math.max(1, Math.min(maxY-1-diff_y, ((Trapezoid) current.figure).getPoint2().getY() + dy)));
                        ((Trapezoid) current.figure).getPoint3().setY(Math.max(1, Math.min(maxY-1-diff_y, ((Trapezoid) current.figure).getPoint3().getY() + dy)));
                        ((Trapezoid) current.figure).getPoint4().setY(Math.max(1+diff_y, Math.min(maxY-1, ((Trapezoid) current.figure).getPoint4().getY() + dy)));

                        x = Math.max(1, Math.min(maxX-1-diff_x14, ((Trapezoid) current.figure).getPoint1().getX() + dx));
                        y = Math.max(1+diff_y, Math.min(maxY-1, ((Trapezoid) current.figure).getPoint1().getY() + dy));
                        current.figure.move(x, y);
                    }
                    current = current.next;
                }
                break;
            case "destroy":
                while (current != null) {
                    Node temp = current.next;
                    current.next = null;
                    current = temp;
                }
                head = null; 
                break;
            case "changeVisibility":
                if (isVisible) {
                    isVisible = false;
                } else {
                    isVisible = true;
                }
                break;
            case "resizeCircles":
                while (current != null) {
                    if (current.figure instanceof Circle) {
                        ((Circle) current.figure).changeRadius();
                    }
                    current = current.next;
                }
                break;
        }
    }
}
