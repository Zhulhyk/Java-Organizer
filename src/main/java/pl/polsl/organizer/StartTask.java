
package pl.polsl.organizer;

import java.util.List;
import lombok.RequiredArgsConstructor;
import pl.polsl.controller.Controller;
import pl.polsl.model.Organizer;
import pl.polsl.view.MainFrame;

/**
 * Starts the controller in the Swing thread.
 *
 * @author Yaroslav Zhulzhyk
 * @version 3.0
 */
@RequiredArgsConstructor
public class StartTask implements Runnable {

    /** Command line parameters. */
    private final List<String> args;

    

    /** Creates the controller and opens the window. */
      @Override
    public void run() {
        Controller controller = new Controller(new Organizer(), new MainFrame());
        controller.start(args);
    }
}

