
package pl.polsl.organizer;

import pl.polsl.controller.Controller;

/**
 * Starts the controller in the Swing thread.
 *
 * @author Yaroslav Zhulzhyk
 * @version 2.0
 */
public class StartTask implements Runnable {

    /** Command line parameters. */
    private String[] args;

    /**
     * Creates the start task.
     *
     * @param args command line parameters
     */
    public StartTask(String[] args) {
        this.args = args;
    }

    /** Creates the controller and opens the window. */
    @Override
    public void run() {
        Controller controller = new Controller();
        controller.start(args);
    }
}
