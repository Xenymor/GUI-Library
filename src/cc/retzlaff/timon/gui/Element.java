package cc.retzlaff.timon.gui;

import java.awt.*;

/**
 * Represents a visual element in the GUI that can be displayed and animated.
 *
 * <p>An Element has a position, dimensions, and an associated image. Elements
 * can be enabled or disabled, and support smooth movement animations through
 * the {@link #move(int, int, float)} method.</p>
 *
 * <p>Example usage:</p>
 * <pre>{@code
 * Image icon = ImageIO.read(new File("icon.png"));
 * Element button = new Element(100, 50, 200, 100, icon, "myButton");
 * view.addElement(button);
 *
 * // Animate movement to new position
 * button.move(300, 200, 5.0f);
 * }</pre>
 *
 * @see View
 * @see Controller
 * @see GUI
 */
public class Element {

    private boolean enabled = true;

    private final Image image;
    private final String name;
    private int x;
    private int y;
    private int width;
    private int height;

    private int targetX;
    private int targetY;
    private float speed;

    /**
     * Creates a new Element with the specified position, dimensions, image, and name.
     *
     * @param startX the initial x-coordinate in pixels
     * @param startY the initial y-coordinate in pixels
     * @param width  the width of the element in pixels
     * @param height the height of the element in pixels
     * @param image  the image to display for this element
     * @param name   a unique identifier for this element, used in click handling
     */
    public Element(int startX, int startY, int width, int height, Image image, String name) {
        this.width = width;
        this.height = height;
        this.image = image;
        this.x = startX;
        this.y = startY;
        this.name = name;

        targetX = x;
        targetY = y;
    }

    /**
     * Sets the width of this element.
     *
     * @param width the new width in pixels
     */
    public void setWidth(int width) {
        this.width = width;
    }

    /**
     * Sets the height of this element.
     *
     * @param height the new height in pixels
     */
    public void setHeight(int height) {
        this.height = height;
    }

    /**
     * Sets whether this element is active (enabled).
     *
     * <p>Disabled elements are not rendered and do not receive click events.</p>
     *
     * @param active {@code true} to enable the element, {@code false} to disable it
     */
    public void setActive(boolean active) {
        this.enabled = active;
    }

    /**
     * Returns whether this element is enabled.
     *
     * @return {@code true} if the element is enabled, {@code false} otherwise
     */
    public boolean isEnabled() {
        return enabled;
    }

    /**
     * Returns the image associated with this element.
     *
     * @return the element's image
     */
    public Image getImage() {
        return image;
    }

    /**
     * Returns the current x-coordinate of this element.
     *
     * @return the x-coordinate in pixels
     */
    public int getX() {
        return x;
    }

    /**
     * Returns the current y-coordinate of this element.
     *
     * @return the y-coordinate in pixels
     */
    public int getY() {
        return y;
    }

    /**
     * Returns the width of this element.
     *
     * @return the width in pixels
     */
    public int getWidth() {
        return width;
    }

    /**
     * Returns the height of this element.
     *
     * @return the height in pixels
     */
    public int getHeight() {
        return height;
    }

    /**
     * Returns the unique name of this element.
     *
     * <p>The name is used to identify the element in the
     * {@link Controller#clicked(Element)} callback.</p>
     *
     * @return the element's name
     */
    public String getName() {
        return name;
    }

    /**
     * Initiates a smooth movement animation to the specified target position.
     *
     * <p>The element will move towards the target coordinates at the specified
     * speed (pixels per frame). The movement is interpolated linearly.</p>
     *
     * @param x     the target x-coordinate in pixels
     * @param y     the target y-coordinate in pixels
     * @param speed the movement speed in pixels per frame
     */
    public void move(int x, int y, float speed) {
        targetX = x;
        targetY = y;
        this.speed = speed;
    }

    /**
     * Updates the element's position for the current frame.
     *
     * <p>This method is called automatically by the GUI's rendering loop.
     * It moves the element towards its target position based on the
     * configured speed.</p>
     */
    public void nextFrame() {
        int dx = targetX - x;
        int dy = targetY - y;

        double length = Math.sqrt(dx * dx + dy * dy);

        if (length >= speed) {
            double factor = speed / length;

            x = (int) (x + dx * factor);
            y = (int) (y + dy * factor);
        }
    }
}
