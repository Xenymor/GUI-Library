package cc.retzlaff.timon.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * Main GUI class that connects Model, View, and Controller in an MVC architecture.
 *
 * <p>This class creates an undecorated Swing window and manages the rendering loop
 * with double buffering. It handles mouse click events and delegates them to the
 * Controller for processing.</p>
 *
 * <p>Example usage:</p>
 * <pre>{@code
 * View view = new View(800, 600, "My Application");
 * Model model = new MyModel(view);
 * Controller controller = new MyController(view, model);
 * GUI gui = new GUI(model, controller, view);
 * }</pre>
 *
 * @see Model
 * @see View
 * @see Controller
 * @see Element
 */
public class GUI {

    private final Model model;
    private final Controller controller;
    private final View view;

    private final MyFrame window;

    private final Map<Element, Component> elementToComponent;
    private final Map<Component, Element> componentToElement;
    private final List<Component> components = new ArrayList<>();

    /**
     * Creates a new GUI instance and displays the window.
     *
     * <p>Initializes the window with the dimensions and title specified in the View,
     * registers all elements for rendering, and makes the window visible.</p>
     *
     * @param model      the Model containing the application data
     * @param controller the Controller handling user interactions
     * @param view       the View defining the window properties and elements
     */
    public GUI(Model model, Controller controller, View view) {
        this.model = model;
        this.controller = controller;

        window = new MyFrame();
        window.setSize(view.width, view.height);
        window.setUndecorated(true);
        window.setTitle(view.title);
        window.addMouseListener(new MyMouseListener());

        this.view = view;
        elementToComponent = new HashMap<>();
        componentToElement = new HashMap<>();
        for (Element element : view.elements) {
            addElement(element);
        }

        window.setVisible(true);
    }

    private void addElement(Element element) {
        JPanel panel = new MyPanel(element);
        window.add(panel);
        elementToComponent.put(element, panel);
        componentToElement.put(panel, element);
        components.add(panel);

        components.sort((c1, c2) -> {
            Element e1 = componentToElement.get(c1);
            Element e2 = componentToElement.get(c2);
            return Integer.compare(e1.getZIndex(), e2.getZIndex());
        });
    }

    /**
     * Closes the GUI window and hides it from the screen.
     *
     * <p>This method does not terminate the application but only hides the window.</p>
     */
    public void quit() {
        window.setVisible(false);
    }

    private class MyFrame extends JFrame {
        final long fps = 60;
        final long frameTime = 1000 / fps;
        private BufferedImage buffer = null;

        @Override
        public void paint(Graphics g) {
            long startTime = System.nanoTime();

            if (buffer == null) {
                buffer = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_ARGB);
            }

            Graphics gfx = buffer.createGraphics();

            gfx.setColor(Color.WHITE);
            gfx.fillRect(0, 0, getWidth(), getHeight());

            for (Component component : components) {
                Element element = componentToElement.get(component);
                if (element.isEnabled()) {
                    component.paint(gfx);
                }
            }

            g.drawImage(buffer, 0, 0, null);

            model.nextFrame();

            for (var element : elementToComponent.keySet()) {
                element.nextFrame();
            }

            long msLeft = frameTime - TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - startTime);
            repaint(msLeft);
        }
    }

    private class MyMouseListener implements MouseListener {
        @Override
        public void mouseClicked(MouseEvent e) {

        }

        @Override
        public void mousePressed(MouseEvent e) {

        }

        @Override
        public void mouseReleased(MouseEvent e) {
            Point location = e.getPoint();
            Element clicked = null;
            for (var element : elementToComponent.keySet()) {
                Rectangle boundingBox = new Rectangle(element.getX(), element.getY(), element.getWidth(), element.getHeight());
                if (boundingBox.contains(location)) {
                    clicked = element;
                    break;
                }
            }
            if (clicked == null) {
                controller.clicked(new Element(e.getX(), e.getY(), 0, 0, null, null));
            }
            controller.clicked(clicked);
        }

        @Override
        public void mouseEntered(MouseEvent e) {

        }

        @Override
        public void mouseExited(MouseEvent e) {

        }
    }

    private static class MyPanel extends JPanel {
        private final Element element;

        public MyPanel(Element element) {
            this.element = element;
            setBackground(new Color(255, 255, 255, 0));
        }

        @Override
        public void paint(Graphics g) {
            g.drawImage(element.getImage(), element.getX(), element.getY(), element.getWidth(), element.getHeight(), null);
        }
    }
}
