
package pl.polsl.controller;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import pl.polsl.model.Organizer;
import pl.polsl.model.OrganizerException;
import pl.polsl.view.MainFrame;


/**
 * Connects the model with the view. Handles parameters and menus.
 *
 * @author Yaroslav Zhulzhyk
 * @version 1.1
 */
public class Controller {
      /** The model. */
    private Organizer model;
     /** The view. */
    private MainFrame view;
    
    
    /** Creates the controller with a new model and view. */
    public Controller() {
    model = new Organizer();
    view = new MainFrame();
    }
    
    
    
   
   public void start(String[] args) {
        view.addTaskListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addTask();
            }
        });
        view.setVisible(true);
    }
     
     
     private void addTask() {
        try {
            int priority = Integer.parseInt(view.getPriority().trim());
            model.addTask(view.getDescription(), priority);
            view.showTasks(model.getTasks());
        } catch (NumberFormatException e) {
            // error
        } catch (OrganizerException e) {
            //error
        }
    }
    
    
    
     
     
    
//     /**
//     * Starts the program. Correct parameters add one task or contact, otherwise the menu opens.
//     *
//     * @param args command line parameters, see Main
//     */
//    public void run(String[] args) {
//      if (args.length == 3 && args[0].equals("task")) { 
//         addTask(args[1], args[2]);
//         view.showTasks(model.getTasks());
//      } else if (args.length == 4 && args[0].equals("contact")){
//          addContact(args[1], args[2], args[3]);
//          view.showContacts(model.getContacts());
//      } else {
//      if (args.length != 0) {
//         view.showError("Wrong parameters. Expected: task description priority"
//                        + " or contact name email phone.");
//            }
//       runMainMenu();
//    }
//   }
//  
//    /** Runs the main menu until the user exits. */
//    private void runMainMenu() {
//        boolean running = true;
//        while (running) {
//           switch (view.readMainMenuChoice()) {
//              case "1" -> runTaskMenu();
//              case "2" -> runContactMenu();
//              case "0" -> running = false;
//              default -> view.showError("Unknown option.");
//            }
//        }
//   }
//         /** Runs the task menu until the user goes back. */
//        private void runTaskMenu() {
//        boolean running = true;
//        while (running) {
//            switch (view.readTaskMenuChoice()) {
//                case "1" -> addTask(view.readText("Task description: "),
//                        view.readText("Priority (1-5): "));
//                case "2" -> removeTask();
//                case "3" -> markTaskDone();
//                case "4" -> assignContact();
//                case "5" -> unassignContact();
//                case "6" -> setTaskDeadline();
//                case "7" -> view.showTasks(model.getTasks());
//                case "0" -> running = false;
//                default -> view.showError("Unknown option.");
//            }
//        }
//    }
//    /** Runs the contact menu until the user goes back. */
//        private void runContactMenu() {
//        boolean running = true;
//        while (running) {
//            switch (view.readContactMenuChoice()) {
//                case "1" -> addContact(view.readText("Name: "),
//                        view.readText("Email: "), view.readText("Phone: "));
//                case "2" -> removeContact();
//                case "3" -> view.showContacts(model.getContacts());
//                case "0" -> running = false;
//                default -> view.showError("Unknown option.");
//            }
//        }
//    }
//      /**
//     * Adds a task and shows the result.
//     *
//     * @param description task text
//     * @param priorityText priority as text
//     */
//        private void addTask(String description, String priorityText) {
//        try {
//            int priority = Integer.parseInt(priorityText.trim());
//            model.addTask(description, priority);
//            view.showMessage("Task added.");
//        } catch (NumberFormatException e) {
//            view.showError("Priority must be a whole number.");
//        } catch (OrganizerException e) {
//            view.showError(e.getMessage());
//        }
//    }
//        
//     /** Asks for a task number and removes the task. */   
//     private void removeTask() {
//        try {
//            model.removeTask(readNumber("Task number: "));
//            view.showMessage("Task removed.");
//        } catch (NumberFormatException e) {
//            view.showError("Task number must be a whole number.");
//        } catch (OrganizerException e) {
//            view.showError(e.getMessage());
//        }
//    }  
//     
//     /** Asks for a task number and marks the task as done. */
//       private void markTaskDone() {
//        try {
//            model.markTaskDone(readNumber("Task number: "));
//            view.showMessage("Task marked as done.");
//        } catch (NumberFormatException e) {
//            view.showError("Task number must be a whole number.");
//        } catch (OrganizerException e) {
//            view.showError(e.getMessage());
//        }
//    }
//       
//      /** Asks for a task and a contact and assigns them. */
//         private void assignContact() {
//        view.showTasks(model.getTasks());
//        view.showContacts(model.getContacts());
//        try {
//            int taskIndex = readNumber("Task number: ");
//            int contactIndex = readNumber("Contact number: ");
//            model.assignContact(taskIndex, contactIndex);
//            view.showMessage("Contact assigned.");
//        } catch (NumberFormatException e) {
//            view.showError("Number must be a whole number.");
//        } catch (OrganizerException e) {
//            view.showError(e.getMessage());
//        }
//    }
//         /** Asks for a task number and takes the contact off it. */
//        private void unassignContact() {
//        try {
//            model.unassignContact(readNumber("Task number: "));
//            view.showMessage("Contact removed from task.");
//        } catch (NumberFormatException e) {
//            view.showError("Task number must be a whole number.");
//        } catch (OrganizerException e) {
//            view.showError(e.getMessage());
//        }
//    }   
//        
//        /** Asks for a task number and a date and sets the deadline. */
//        private void setTaskDeadline() {
//        view.showTasks(model.getTasks());
//        try {
//            int taskIndex = readNumber("Task number: ");
//            LocalDate deadline = LocalDate.parse(view.readText("Deadline (YYYY-MM-DD): "));
//            model.setTaskDeadline(taskIndex, deadline);
//            view.showMessage("Deadline set.");
//        } catch (NumberFormatException e) {
//            view.showError("Task number must be a whole number.");
//        } catch (DateTimeParseException e) {
//            view.showError("Deadline must be a real date like 2026-11-15.");
//        } catch (OrganizerException e) {
//            view.showError(e.getMessage());
//        }
//    }    
//         /**
//     * Adds a contact and shows the result.
//     *
//     * @param name name
//     * @param email email
//     * @param phone phone number
//     */
//           private void addContact(String name, String email, String phone) {
//        try {
//            model.addContact(name, email, phone);
//            view.showMessage("Contact added.");
//        } catch (OrganizerException e) {
//            view.showError(e.getMessage());
//        }
//    }
//       /** Asks for a contact number and removes the contact. */
//        private void removeContact() {
//        try {
//            model.removeContact(readNumber("Contact number: "));
//            view.showMessage("Contact removed.");
//        } catch (NumberFormatException e) {
//            view.showError("Contact number must be a whole number.");
//        } catch (OrganizerException e) {
//            view.showError(e.getMessage());
//        }
//    }
//         
//        /**
//     * Reads a number from the list and changes it to an index.
//     *
//     * @param prompt text shown to the user
//     * @return typed number minus 1
//     * @throws NumberFormatException if the text is not a number
//     */
//       private int readNumber(String prompt) {
//        return Integer.parseInt(view.readText(prompt)) - 1;
//    }



    
}
