package cc.retzlaff.timon.gui;

/**
 * Abstract base class for the Controller component in the MVC architecture.
 *
 * <p>The Controller handles user interactions, specifically mouse click events
 * on {@link Element} objects. Subclasses must implement the {@link #clicked(Element)}
 * method to define the application's response to user clicks.</p>
 *
 * <p>Example implementation:</p>
 * <pre>{@code
 * public class MyController extends Controller {
 *     public MyController(View view, Model model) {
 *         super(view, model);
 *     }
 *
 *     @Override
 *     public void clicked(Element clicked) {
 *         if (clicked.getName().equals("exitButton")) {
 *             // Handle exit button click
 *         }
 *     }
 * }
 * }</pre>
 *
 * @see View
 * @see Model
 * @see Element
 * @see GUI
 */
public abstract class Controller {

    /**
     * The View associated with this Controller.
     */
    final View view;

    /**
     * The Model associated with this Controller.
     */
    final Model model;

    /**
     * Creates a new Controller with the specified View and Model.
     *
     * @param view  the View to associate with this Controller
     * @param model the Model to associate with this Controller
     */
    protected Controller(View view, Model model) {
        this.view = view;
        this.model = model;
    }

    /**
     * Called when an Element is clicked by the user.
     *
     * <p>Implement this method to handle mouse click events on elements.
     * Use {@link Element#getName()} to identify which element was clicked.</p>
     *
     * @param clicked the Element that was clicked or if none was clicked an element containing the clicks position
     */
    public abstract void clicked(Element clicked);
}
