//package pl.polsl.view;
//
//
//
//import java.util.List;
//import java.util.Scanner;
//import pl.polsl.model.Contact;
//import pl.polsl.model.Task;
///**
// * Console view. Shows menus and data and reads user input.
// *
// * @author Yaroslav Zhulzhyk
// * @version 1.1
// */
//public class ConsoleView {
//      
//    /** Reads input from the console. */
//    private Scanner scanner; 
//    /** True when there is no more input, e.g.  */
//    private boolean inputEnded;
//    /** Creates the view. */
//    public ConsoleView() {
//        scanner = new Scanner(System.in);
//        inputEnded = false;
//    }
//    
//    
//     /**
//     * Shows the main menu and reads the choice.
//     *
//     * @return chosen option, "0" if there is no more input
//     */
//    public String readMainMenuChoice() {
//        System.out.println();
//        System.out.println("=== ORGANIZER ===");
//        System.out.println("1 - tasks");
//        System.out.println("2 - contacts");
//        System.out.println("0 - exit");
//        return readChoice();
//    }
//    
//     /**
//     * Shows the task menu and reads the choice.
//     *
//     * @return chosen option, "0" if there is no more input
//     */
//    public String readTaskMenuChoice() {
//     System.out.println();
//        System.out.println("--- TASKS ---");
//        System.out.println("1 - add task");
//        System.out.println("2 - remove task");
//        System.out.println("3 - mark task as done");
//        System.out.println("4 - assign contact to task");
//        System.out.println("5 - remove contact from task");
//        System.out.println("6 - set task deadline");
//        System.out.println("7 - show tasks");
//        System.out.println("0 - back");
//        return readChoice();
//    }
//    
//    
//        /**
//        * Shows the contact menu and reads the choice.
//        *
//        * @return chosen option, "0" if there is no more input
//        */
//        public String readContactMenuChoice() {
//        System.out.println();
//        System.out.println("--- CONTACTS ---");
//        System.out.println("1 - add contact");
//        System.out.println("2 - remove contact");
//        System.out.println("3 - show contacts");
//        System.out.println("0 - back");
//        return readChoice();
//    }
//    
//     
//      /**
//     * Shows a prompt and reads one line.
//     *
//     * @param prompt text shown to the user
//     * @return typed text, empty if there is no more input
//     */   
//   public String readText(String prompt) {
//       System.out.print(prompt);
//       if(!scanner.hasNextLine()) {
//           inputEnded = true; 
//           return "";
//       }
//       return scanner.nextLine().trim();
//   }
//   
//   /**
//     * Shows the task list.
//     *
//     * @param tasks tasks to show
//     */
//   public void showTasks(List<Task> tasks) {
//       if(tasks.isEmpty()){
//           System.out.println("No tasks.");
//           return;
//       }
//       System.out.println("Your tasks (" + tasks.size() + "):");
//       for (int i = 0; i < tasks.size(); i++) {
//           Task task = tasks.get(i);
//           String status = task.isDone() ? "[x]" : "[ ]";
//           String line = (i + 1) + ". " + task.getDescription() 
//                  + "(Priority: " + task.getPriority() + "  " +status;
//           
//           if (task.getDeadLine() != null) {
//           line = line + ", deadline " + task.getDeadLine();
//           }
//           line = line + ")";
//           if(task.getContact() != null) {
//           line = line + " ->" + task.getContact().getName();
//           }
//           System.out.println(line);
//       }
//   }
//  /**
//     * Shows the contact list.
//     *
//     * @param contacts contacts to show
//     */
//   public void showContacts(List<Contact> contacts) {
//       if(contacts.isEmpty()) {
//           System.out.println("No contacts");
//           return;
//       }
//          System.out.println("(Your contacts: " + contacts.size() + "):");
//       for (int i = 0; i < contacts.size(); i++) {
//           Contact contact = contacts.get(i);
//           System.out.println((i + 1) + ". " + contact.getName() + ", "
//                    + contact.getEmail() + ", " + contact.getPhone());
//       }
//   }
//   /**
//     * Shows a message.
//     *
//     * @param message text to show
//     */
//   public void showMessage(String message) {
//        System.out.println(message);
//    }
//    /**
//     * Shows an error.
//     *
//     * @param message error text
//     */
//     public void showError(String message) {
//        System.out.println("Error: " + message);
//    }
//
//     /**
//     * Reads the menu choice.
//     *
//     * @return typed option, "0" if there is no more input
//     */
//     private String readChoice() {
//     String choice = readText("Choose option: ");
//     
//     if (inputEnded) {
//     return "0";
//     }
//     return choice;
//     }   
//}



