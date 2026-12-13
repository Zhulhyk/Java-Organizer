
package pl.polsl.controller;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import lombok.RequiredArgsConstructor;
import pl.polsl.model.Organizer;
import pl.polsl.model.OrganizerException;
import pl.polsl.view.MainFrame;


/**
 * Connects the model with the window. Reacts to buttons and parameters.
 *
 * @author Yaroslav Zhulzhyk
 * @version 3.0
 */
@RequiredArgsConstructor
public class Controller {
      /** The model. */
    private final Organizer model;
     /** The view. */
    private final  MainFrame view;
    
    
    
    
    
    
   
    /**
     * Connects the buttons, opens the window and reads the parameters.
     *
     * @param args command line parameters, see Main
     */
  public void start(List<String> args) {
        view.addButtonListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleButton(e.getActionCommand());
            }
        });
        refresh();
        view.setVisible(true);
        readArgs(args);
    }
  
     
  
  
    /**
     * Runs the action of the clicked button and refreshes the tables.
     *
     * @param command action command of the button
     */
  private void handleButton(String command) {
        Command action = Command.valueOf(command);
        switch (action) {
            case ADD_TASK -> addTask();
            case REMOVE_TASK -> removeTask();
            case MARK_DONE -> markTaskDone();
            case ADD_CONTACT -> addContact();
            case REMOVE_CONTACT -> removeContact();
            case ASSIGN -> assignContact();
            case UNASSIGN -> unassignContact();
            case SET_DEADLINE -> setTaskDeadline();
        }
        refresh();
    }

  
    /** Shows the current tasks and contacts in the window. */
        private void refresh() {
        view.showTasks(model.getTasks());
        view.showSummary(model.getTasks().size(), model.countDoneTasks());
        view.showContacts(model.getContacts());
        view.showContactNames(model.getContactNames());
    }
     
    /** Adds a task from the form. */
       private void addTask() {
        try {
            int priority = Integer.parseInt(view.getPriority().trim());
            model.addTask(view.getDescription(), priority);
            view.clearTaskForm();
            view.showMessage("Task added.");
        } catch (NumberFormatException e) {
            view.showError("Priority must be a whole number from 1 to 5.");
        } catch (OrganizerException e) {
            view.showError(e.getMessage());
        }
    }
    /** Removes the selected task. */
     private void removeTask() {
        try {
            model.removeTask(view.getSelectedTask());
            view.showMessage("Task removed.");
        } catch (OrganizerException e) {
            view.showError(e.getMessage());
        }
    }

    /** Marks the selected task as done. */
    private void markTaskDone() {
        try {
            model.markTaskDone(view.getSelectedTask());
            view.showMessage("Task marked as done.");
        } catch (OrganizerException e) {
            view.showError(e.getMessage());
        }
    }
    
    /** Adds a contact from the form. */
    private void addContact() {
        try {
            model.addContact(view.getContactName(), view.getEmail(), view.getPhone());
            view.clearContactForm();
            view.showMessage("Contact added.");
        } catch (OrganizerException e) {
            view.showError(e.getMessage());
        }
    }

    /** Removes the selected contact. */
    private void removeContact() {
        try {
            model.removeContact(view.getSelectedContact());
            view.showMessage("Contact removed.");
        } catch (OrganizerException e) {
            view.showError(e.getMessage());
        }
    }
    
    /** Assigns the contact chosen in the list to the selected task. */
    private void assignContact() {
        try {
            model.assignContact(view.getSelectedTask(), view.getChosenContact());
            view.showMessage("Contact assigned.");
        } catch (OrganizerException e) {
            view.showError(e.getMessage());
        }
    }

    /** Takes the contact off the selected task. */
    private void unassignContact() {
        try {
            model.unassignContact(view.getSelectedTask());
            view.showMessage("Contact removed from task.");
        } catch (OrganizerException e) {
            view.showError(e.getMessage());
        }
    }
    
    /** Sets the typed deadline for the selected task. */
     private void setTaskDeadline() {
        try {
            LocalDate deadline = LocalDate.parse(view.getDeadline().trim());
            model.setTaskDeadline(view.getSelectedTask(), deadline);
            view.showMessage("Deadline set.");
        } catch (DateTimeParseException e) {
            view.showError("Deadline must be a real date like 2026-12-01.");
        } catch (OrganizerException e) {
            view.showError(e.getMessage());
        }
    }
     
    /**
     * Puts correct parameters into the form, shows an error for wrong ones.
     *
     * @param args command line parameters
     */
      private void readArgs(List<String> args) {
        if (args.size() == 3 && args.get(0).equals("task")) {
            view.setTaskForm(args.get(1), args.get(2));
        } else if (args.size() == 4 && args.get(0).equals("contact")) {
            view.setContactForm(args.get(1), args.get(2), args.get(3));
        } else if (!args.isEmpty()) {
            view.showError("Wrong parameters. Expected: task description priority"
                    + " or contact name email phone.");
        }
    }

    

}
