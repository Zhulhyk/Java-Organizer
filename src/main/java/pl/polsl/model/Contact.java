package pl.polsl.model;

/**
 * A person saved in the organizer.
 *
 * @param name name, e.g. "Jan Kowalski"
 * @param email email, e.g. "Ajax@mail.pl"
 * @param phone phone number, digits only, can start with "+"
 * @author Yaroslav Zhulzhyk
 * @version 3.0
 */
public record Contact(String name, String email, String phone) {
}
