
package pl.polsl.model;
 /**
 * A person saved in the organizer.
 *
 * @author Yaroslav Zhulzhyk
 * @version 1.0
 */
public class Contact {
    /** Name, e.g. "Jan ". */
    private String name;
    /** Email, e.g. "name@mail.pl". */
    private String email;
     /** Phone number, digits only, can start with "+". */
    private String phone;
    
    
     /**
     * Creates a contact.
     *
     * @param name name
     * @param email email
     * @param phone phone number
     */
    public Contact(String name, String email,String phone){
    this.name = name;
    this.email = email;
    this.phone = phone; 
    }

    /**
     * Gets the name.
     *
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the email.
     *
     * @return email
     */
    public String getEmail() {
        return email;
    }

    
    /**
     * Gets the phone number.
     *
     * @return phone number
     */
    public String getPhone() {
        return phone;
    }
}
