
package pl.polsl.organizer;

import pl.polsl.controller.Controller;

/**
 *
 * @author yarek
 */
public class StartTask implements Runnable {

   
    private String[] args;

   
    public StartTask(String[] args) {
        this.args = args;
    }

   
    @Override
    public void run() {
        Controller controller = new Controller();
        controller.start(args);
    }
}
