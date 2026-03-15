package test;

import cc.retzlaff.timon.gui.Element;
import cc.retzlaff.timon.gui.Model;
import cc.retzlaff.timon.gui.View;

import java.util.List;

public class MyModel extends Model {
    private List<Element> elements;
    int counter = 0;

    public MyModel(View view) {
        super(view);
    }

    @Override
    public void nextFrame() {
        if (elements == null) {
            elements = view.getElements();
        }

        if (counter % 120 == 0) {
            for (Element element : elements) {
                element.move((int) (Math.random() * view.getWidth()), (int) (Math.random() * view.getHeight()), 4);
            }
        }
        counter++;
    }
}
