package test;

import cc.retzlaff.timon.gui.Controller;
import cc.retzlaff.timon.gui.Element;
import cc.retzlaff.timon.gui.Model;
import cc.retzlaff.timon.gui.View;

public class MyController extends Controller {
    public MyController(View view, Model model) {
        super(view, model);
    }

    @Override
    public void clicked(Element clicked) {
        if (clicked.getName() != null && clicked.getName().equals("Tux")) {
            clicked.setActive(false);
        }
    }
}
