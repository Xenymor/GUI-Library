package cc.retzlaff.timon.gui;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents the View component in the MVC architecture.
 *
 * <p>The View defines the window properties (dimensions and title) and manages
 * a collection of {@link Element} objects that are displayed in the GUI.</p>
 *
 * <p>Example usage:</p>
 * <pre>{@code
 * View view = new View(800, 600, "My Application");
 * Element button = new Element(10, 10, 100, 50, image, "myButton");
 * view.addElement(button);
 * }</pre>
 *
 * @see Element
 * @see Model
 * @see Controller
 * @see GUI
 */
public final class View {

    /**
     * The width of the window in pixels.
     */
    final int width;

    /**
     * The height of the window in pixels.
     */
    final int height;

    /**
     * The title of the window.
     */
    final String title;

    /**
     * The list of elements displayed in this View.
     */
    final List<Element> elements;

    /**
     * Creates a new View with the specified dimensions and title.
     *
     * @param width  the width of the window in pixels
     * @param height the height of the window in pixels
     * @param title  the title displayed in the window title bar
     */
    public View(int width, int height, String title) {
        this.width = width;
        this.height = height;
        this.title = title;

        elements = new ArrayList<>();
    }

    /**
     * Adds an Element to this View.
     *
     * <p>The element will be rendered and can receive click events once
     * the GUI is created.</p>
     *
     * @param element the Element to add to this View
     */
    public void addElement(Element element) {
        elements.add(element);
    }

    public List<Element> getElements() {
        return new ArrayList<>(elements);
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public String getTitle() {
        return title;
    }
}
