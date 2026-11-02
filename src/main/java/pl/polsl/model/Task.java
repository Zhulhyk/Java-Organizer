package pl.polsl.model;

import java.time.LocalDate;

/**
 * A single task in the organizer.
 *
 * @author Yaroslav Zhulzhyk
 * @version 1.1
 */
public class Task {
    /** What has to be done, e.g. "Buy milk". */
    private String description;
    /** Priority from 1 (low) to 5 (high). */
    private int priority;
    /** True if the task is done. */
    private boolean done;
    
    /** Contact of this task, null if not set. */
    private Contact contact;
    /** Deadline of this task, null if not set. */
    private LocalDate deadline;
    
    
     /**
     * Creates a new task. It is not done and has no contact or deadline yet.
     *
     * @param description what has to be done
     * @param priority priority of the task
     */
    public Task(String description, int priority){
     this.description = description;
     this.priority = priority;
     this.done = false;
     this.contact = null;
     this.deadline = null;
    }
    
    
    /**
     * Gets the task text.
     *
     * @return task text
     */
    public String getDescription() {
        return description;
    }   
    /**
     * Gets the priority.
     *
     * @return priority from 1 to 5
     */
    public int getPriority() {
        return priority;
    }
    /**
     * Checks if the task is done.
     *
     * @return true if done
     */
    public boolean isDone() {
        return done;
    }
    /** Marks the task as done. */
    public void makeDone() {
      done = true;
    }
    /**
     * Gets the contact.
     *
     * @return contact or null
     */
    public Contact getContact() {
        return contact;
    }
    /**
     * Sets the contact. Null removes it.
     *
     * @param contact new contact or null
     */
    public void setContact(Contact contact) {
    this.contact = contact;
    }
    /**
     * Gets the deadline.
     *
     * @return deadline or null
     */
    public LocalDate getDeadLine() {
        return deadline;
    }
    /**
     * Sets the deadline.
     *
     * @param deadline new deadline
     */
    public void setDeadLine(LocalDate deadline) {
    this.deadline = deadline;
    }

   
}
