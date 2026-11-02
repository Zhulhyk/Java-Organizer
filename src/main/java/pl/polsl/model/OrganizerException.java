
package pl.polsl.model;
  /**
 * Thrown by the model when the user gives wrong data.
 *
 * @author Yaroslav Zhulzhyk
 * @version 1.0
 */
public class OrganizerException extends Exception {
      /**
     * Creates the exception.
     *
     * @param message error text shown to the user
     */
    public OrganizerException(String message) {
        super(message);
    }
}
