package cc.retzlaff.timon.gui;

/**
 * Abstract base class for the Model component in the MVC architecture.
 *
 * <p>The Model holds the application data and logic. Subclasses must implement
 * the {@link #nextFrame()} method which is called on every frame to update
 * the application state.</p>
 *
 * <p>Example implementation:</p>
 * <pre>{@code
 * public class MyModel extends Model {
 *     public MyModel(View view) {
 *         super(view);
 *     }
 *
 *     @Override
 *     public void nextFrame() {
 *         // Update application state here
 *     }
 * }
 * }</pre>
 *
 * @see View
 * @see Controller
 * @see GUI
 */
public abstract class Model {

    /**
     * The View associated with this Model.
     */
    public final View view;

    /**
     * Creates a new Model with the specified View.
     *
     * @param view the View to associate with this Model
     */
    protected Model(View view) {
        this.view = view;
    }

    /**
     * Called once per frame to update the application state.
     *
     * <p>This method is invoked by the GUI's rendering loop approximately
     * every 20 milliseconds (50 FPS). Implement this method to update
     * your application's data and logic.</p>
     */
    public abstract void nextFrame();

}

