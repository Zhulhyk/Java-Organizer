package pl.polsl.organizer;

import java.util.List;
import javax.swing.SwingUtilities;

/**
 * Main class of the program.
 *
 * @author Yaroslav Zhulzhyk
 * @version 3.0
 */
public class Main {

    /** Default constructor, not used. */
    public Main() {
    }

    /**
     * Starts the program. Parameters are optional start values for the forms:
     * <ul>
     * <li>{@code task description priority}, e.g. {@code task "Buy milk" 3},
     * priority from 1 to 5</li>
     * <li>{@code contact name email phone}, e.g.
     * {@code contact "Jan Kowalski" jan@mail.pl 123456789}</li>
     * </ul>
     * Put values with spaces in quotes. With no parameters the window opens
     * with empty forms, wrong ones show an error.
     *
     * @param args command line parameters
     */
    
     public static void main(String[] args) {
       SwingUtilities.invokeLater(new StartTask(List.of(args)));
    }
}