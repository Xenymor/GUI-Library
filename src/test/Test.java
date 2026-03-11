package test;

import cc.retzlaff.timon.gui.*;

import javax.imageio.ImageIO;
import javax.imageio.stream.FileImageInputStream;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class Test {
    public static void main(String[] args) throws IOException, InterruptedException {
        View view = new View(800, 800, "test.Test");
        Model model = new MyModel(view);
        Controller controller = new MyController(view, model);

        Image tux = ImageIO.read(new FileImageInputStream(new File("data/Tux.png")));

        Element test = new Element(0, 0, 400, 400, tux, "Tux");

        view.addElement(test);

        test.move(200, 100, 4);

        GUI gui = new GUI(
                model,
                controller,
                view
        );

        Thread.sleep(3000);
        gui.quit();
    }
}