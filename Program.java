package Lab6;

import javax.swing.*;
import java.awt.*;
import java.util.Random;
import Lab6.containers.ArrayContainer;
import Lab6.containers.ListContainer;
import Lab6.shapes.Figure;
import Lab6.shapes.Circle;
import Lab6.shapes.Ellipse;
import Lab6.shapes.Quadrangle;
import Lab6.shapes.Rectangle;
import Lab6.shapes.Rhomb;
import Lab6.shapes.Trapezoid;

public class Program {
    public static void main(String args[]) {
        SwingUtilities.invokeLater(() -> {
            MainWindow mainWindow = new MainWindow("Фигурки");
            mainWindow.setVisible(true);
        });
    }
}

class MainWindow extends JFrame {
    private Random random = new Random();
    private String cont = null;

    MainWindow(String winTitle) {

        super(winTitle);
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        DrawingPanel drawingPanel = new DrawingPanel();
        add(drawingPanel);
        
        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        JMenu menu = new JMenu("Контейнер");
        menuBar.add(menu);

        JMenu menuArray = new JMenu("Массив");
        menu.add(menuArray);
        JMenu menuList = new JMenu("Список");
        menu.add(menuList);

        JMenuItem menuCreateA = new JMenuItem("Создать");
        menuArray.add(menuCreateA);
        menuCreateA.addActionListener(e -> {
            if (cont == null) {
                cont = "array";
                drawingPanel.createContainerArray();
            }
            else {
                JOptionPane.showMessageDialog(drawingPanel, "Контейнер уже создан");
            }
        });

        JMenuItem menuCreateL = new JMenuItem("Создать");
        menuList.add(menuCreateL);
        menuCreateL.addActionListener(e -> {
            if (cont == null) {
                cont = "list";
                drawingPanel.createContainerList();
            }
            else {
                JOptionPane.showMessageDialog(drawingPanel, "Контейнер уже создан");
            }
        });

        JMenuItem menuShowA = new JMenuItem("Добавить");
        menuArray.add(menuShowA);
        menuShowA.addActionListener(e -> {
            if (cont == "array") {
                drawingPanel.createFigure(cont);
            }
        });

        JMenuItem menuShowL = new JMenuItem("Добавить");
        menuList.add(menuShowL);
        menuShowL.addActionListener(e -> {
            if (cont == "list") {
                drawingPanel.createFigure(cont);
            }
        });

        JMenuItem menuMoveA = new JMenuItem("Переместить");
        menuArray.add(menuMoveA);
        menuMoveA.addActionListener(e -> {
            if (cont == "array") {
                drawingPanel.callIterator(cont, "move");
            }
        });

        JMenuItem menuMoveL = new JMenuItem("Переместить");
        menuList.add(menuMoveL);
        menuMoveL.addActionListener(e -> {
            if (cont == "list") {
                drawingPanel.callIterator(cont, "move");
            }
        });

        JMenuItem menuVisibleA = new JMenuItem("Изменить видимость");
        menuArray.add(menuVisibleA);
        menuVisibleA.addActionListener(e -> {
            if (cont == "array") {
                drawingPanel.callIterator(cont, "changeVisibility");
            }
        });

        JMenuItem menuVisibleL = new JMenuItem("Изменить видимость");
        menuList.add(menuVisibleL);
        menuVisibleL.addActionListener(e -> {
            if (cont == "list") {
                drawingPanel.callIterator(cont, "changeVisibility");
            }
        });

        JMenuItem menuCirclesA = new JMenuItem("Изменить радиус фигур Circles");
        menuArray.add(menuCirclesA);
        menuCirclesA.addActionListener(e -> {
            if (cont == "array") {
                drawingPanel.callIterator(cont, "resizeCircles");
            }
        });

        JMenuItem menuCirclesL = new JMenuItem("Изменить радиус фигур Circles");
        menuList.add(menuCirclesL);
        menuCirclesL.addActionListener(e -> {
            if (cont == "list") {
                drawingPanel.callIterator(cont, "resizeCircles");
            }
        });

        JMenuItem menuDestroyA = new JMenuItem("Уничтожить");
        menuArray.add(menuDestroyA);
        menuDestroyA.addActionListener(e -> {
            if (cont == "array") {
                drawingPanel.callIterator(cont, "destroy");
                cont = null;
            }
        });

        JMenuItem menuDestroyL = new JMenuItem("Уничтожить");
        menuList.add(menuDestroyL);
        menuDestroyL.addActionListener(e -> {
            if (cont == "list") {
                drawingPanel.callIterator(cont, "destroy");
                cont = null;
            }
        });
    }
}

class DrawingPanel extends JPanel {
    private ArrayContainer arrayContainer;
    private ListContainer listContainer;
    private Random random = new Random();

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setStroke(new BasicStroke(3.0f));
        if (arrayContainer != null) {
            arrayContainer.showFigures(g2);
        }
        if (listContainer != null) {
            listContainer.showFigures(g2);
        }
    }

    void createContainerArray() {
        if (arrayContainer == null) {
            arrayContainer = new ArrayContainer(getWidth(), getHeight());
        }
    }

    void createContainerList() {
        if (listContainer == null) {
            listContainer = new ListContainer(getWidth(), getHeight());
        }
    }

    void createFigure(String cont) {
        int x1, y1, x2, y2, x3, y3, x4, y4;
        int figureType = random.nextInt(6);
        if (cont == "array" && arrayContainer != null) {
            switch (figureType) {
                case 0:
                    arrayContainer.addFigure(new Circle(getWidth(), getHeight(), random.nextInt(840) + 80, random.nextInt(500) + 80));
                    break;
                case 1:
                    arrayContainer.addFigure(new Ellipse(getWidth(), getHeight(), random.nextInt(600) + 160, random.nextInt(500) + 80));
                    break;
                case 2:
                    x1 = random.nextInt(340)+160; y1 = random.nextInt(200)+100;
                    x2 = x1 + random.nextInt(30)+30; y2 = y1 + random.nextInt(10)+20;
                    x3 = x2 + random.nextInt(30)+30; y3 = y2 + random.nextInt(30)+30;
                    x4 = x1 - (random.nextInt(30)+30); y4 = y3 - (random.nextInt(30)+30);
                    arrayContainer.addFigure(new Quadrangle(getWidth(), getHeight(), x1, y1, x2, y2, x3, y3, x4, y4));
                    break;
                case 3:
                    x1 = random.nextInt(340)+160; y1 = random.nextInt(200)+100;
                    x2 = x1 + random.nextInt(250)+50; y2 = y1;
                    x3 = x2; y3 = y2 + random.nextInt(170)+30;
                    x4 = x1; y4 = y3;
                    arrayContainer.addFigure(new Rectangle(getWidth(), getHeight(), x1, y1, x2, y2, x3, y3, x4, y4));
                    break;
                case 4:
                    x1 = random.nextInt(340)+160; y1 = random.nextInt(200)+100;
                    x2 = x1 + random.nextInt(40)+20; y2 = y1 - (random.nextInt(40)+20);
                    x3 = x2 + (x2-x1); y3 = y1;
                    x4 = x2; y4 = y1 + (y1-y2);
                    arrayContainer.addFigure(new Rhomb(getWidth(), getHeight(), x1, y1, x2, y2, x3, y3, x4, y4));
                    break;
                case 5:
                    x1 = random.nextInt(340)+160; y1 = random.nextInt(200)+100;
                    x2 = x1 + random.nextInt(40)+20; y2 = y1 - (random.nextInt(40)+20);
                    x3 = x2 + random.nextInt(50)+50; y3 = y2;
                    x4 = x3 + random.nextInt(40)+20; y4 = y1;
                    arrayContainer.addFigure(new Trapezoid(getWidth(), getHeight(), x1, y1, x2, y2, x3, y3, x4, y4));
                    break;
            }
            repaint();
        }
        if (cont == "list" && listContainer != null) {
            switch (figureType) {
                case 0:
                    listContainer.addFigure(new Circle(getWidth(), getHeight(), random.nextInt(840) + 80, random.nextInt(500) + 80));
                    break;
                case 1:
                    listContainer.addFigure(new Ellipse(getWidth(), getHeight(), random.nextInt(600) + 160, random.nextInt(500) + 80));
                    break;
                case 2:
                    x1 = random.nextInt(340)+160; y1 = random.nextInt(200)+100;
                    x2 = x1 + random.nextInt(30)+30; y2 = y1 + random.nextInt(10)+20;
                    x3 = x2 + random.nextInt(30)+30; y3 = y2 + random.nextInt(30)+30;
                    x4 = x1 - (random.nextInt(30)+30); y4 = y3 - (random.nextInt(30)+30);
                    listContainer.addFigure(new Quadrangle(getWidth(), getHeight(), x1, y1, x2, y2, x3, y3, x4, y4));
                    break;
                case 3:
                    x1 = random.nextInt(340)+160; y1 = random.nextInt(200)+100;
                    x2 = x1 + random.nextInt(250)+50; y2 = y1;
                    x3 = x2; y3 = y2 + random.nextInt(170)+30;
                    x4 = x1; y4 = y3;
                    listContainer.addFigure(new Rectangle(getWidth(), getHeight(), x1, y1, x2, y2, x3, y3, x4, y4));
                    break;
                case 4:
                    x1 = random.nextInt(340)+160; y1 = random.nextInt(200)+100;
                    x2 = x1 + random.nextInt(40)+20; y2 = y1 - (random.nextInt(40)+20);
                    x3 = x2 + (x2-x1); y3 = y1;
                    x4 = x2; y4 = y1 + (y1-y2);
                    listContainer.addFigure(new Rhomb(getWidth(), getHeight(), x1, y1, x2, y2, x3, y3, x4, y4));
                    break;
                case 5:
                    x1 = random.nextInt(340)+160; y1 = random.nextInt(200)+100;
                    x2 = x1 + random.nextInt(40)+20; y2 = y1 - (random.nextInt(40)+20);
                    x3 = x2 + random.nextInt(50)+50; y3 = y2;
                    x4 = x3 + random.nextInt(40)+20; y4 = y1;
                    listContainer.addFigure(new Trapezoid(getWidth(), getHeight(), x1, y1, x2, y2, x3, y3, x4, y4));
                    break;
            }
            repaint();
        }
    }

    void callIterator(String cont, String action) {
        if (cont == "array") {
            arrayContainer.iterate(action);
            if (action == "destroy") {
                arrayContainer = null;
                System.out.println("Массив уничтожен");
            }
            repaint();
        }
        if (cont == "list") {
            listContainer.iterate(action);
            if (action == "destroy") {
                listContainer = null;
                System.out.println("Список уничтожен");
            }
            repaint();
        }
    }
}
