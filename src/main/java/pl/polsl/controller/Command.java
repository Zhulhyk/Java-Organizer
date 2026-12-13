package pl.polsl.controller;

/**
 * Actions that the buttons of the window can start.
 * The action command of every button is the name of one constant.
 *
 * @author Yaroslav Zhulzhyk
 * @version 3.0
 */
public enum Command {
    /** Add a task from the form. */
    ADD_TASK,
    /** Remove the selected task. */
    REMOVE_TASK,
    /** Mark the selected task as done. */
    MARK_DONE,
    /** Add a contact from the form. */
    ADD_CONTACT,
    /** Remove the selected contact. */
    REMOVE_CONTACT,
    /** Assign the chosen contact to the selected task. */
    ASSIGN,
    /** Take the contact off the selected task. */
    UNASSIGN,
    /** Set the deadline of the selected task. */
    SET_DEADLINE
}
