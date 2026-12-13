package pl.polsl.model;

import java.time.LocalDate;
import lombok.With;

/**
 * One task in the organizer. A record, so it cannot be changed:
 * use the withX methods to get a changed copy.
 *
 * @param description what has to be done, e.g. "Buy milk"
 * @param priority priority from 1 (low) to 5 (high)
 * @param done true if the task is done
 * @param contact contact of this task, null if not set
 * @param deadline deadline of this task, null if not set
 * @author Yaroslav Zhulzhyk
 * @version 3.0
 */

@With
public record Task(String description, int priority, boolean done,
        Contact contact, LocalDate deadline) {

      /**
     * Creates a new task: not done, without a contact and a deadline.
     *
     * @param description what has to be done
     * @param priority priority from 1 to 5
     */
    public Task(String description, int priority) {
        this(description, priority, false, null, null);
    }
}
