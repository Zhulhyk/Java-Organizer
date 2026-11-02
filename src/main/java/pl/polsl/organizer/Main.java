package pl.polsl.organizer;

import javax.swing.SwingUtilities;
import pl.polsl.controller.Controller;

/**
 * Main class of the program.
 *
 * @author Yaroslav Zhulzhyk
 * @version 1.1
 */
public class Main {

    /** Default constructor, not used. */
    public Main() {
    }

    /**
     * Starts the program.
     * <p>
     * Parameters, in this order:
     * <ol>
     * <li>{@code task description priority}, e.g. {@code task "Buy milk" 3},
     * priority from 1 to 5</li>
     * <li>{@code contact name email phone}, e.g.
     * {@code contact "Jan Kowalski" jan@mail.pl 123456789}</li>
     * </ol>
     * Put values with spaces in quotes. With no parameters or wrong ones
     * the menu opens.
     *
     * @param args command line parameters
     */
    
    
    
    
    
     public static void main(String[] args) {
        SwingUtilities.invokeLater(new StartTask(args));
    }
}