
package pl.polsl.model;

import java.time.LocalDate;
import java.util.ArrayList; 
import java.util.List; 

/**
 * Keeps tasks and contacts and checks all data before saving it.
 *
 * @author Yaroslav Zhulzhyk
 * @version 3.0
 */
public class Organizer {
     /** Lowest priority. */
    private final int minPriority = 1;
    /** Highest priority. */
    private final int maxPriority = 5;
    /** Regex for email. */
    private final String emailPattern = "[^@\\s]+@[^@\\s]+\\.[^@\\s]+";
    /** Regex for phone number. */
    private final String phonePattern = "\\+?[0-9]{9,15}";

    /** List of tasks. */
    private List<Task> tasks;
    /** List of contacts. */
    private List<Contact> contacts;
    
     /** Creates an organizer with empty lists. */
    public Organizer() {
        tasks = new ArrayList<>();
        contacts = new ArrayList<>();
}
    
    
    /**
     * Adds a task to the list.
     *
     * @param description task text
     * @param priority priority from 1 to 5
     * @throws OrganizerException if the text is empty or the priority is wrong
     */
    public void addTask(String description, int priority) throws
  OrganizerException{
        if(description == null || description.isBlank()){
            throw new OrganizerException("Task description cannot be empty");
        }
        if(priority > maxPriority || priority < minPriority) {
            throw new OrganizerException("Priority must be from " + minPriority
                    + " to " + maxPriority + ".");
        }
        tasks.add(new Task(description.trim(), priority));
    }

    /**
     * Removes a task.
     *
     * @param index task index, starts from 0
     * @throws OrganizerException if the task does not exist
     */
     public void removeTask(int index) throws OrganizerException{
         checkTaskIndex(index);
         tasks.remove(index);
     }
     
     
     /**
     * Marks a task as done.
     *
     * @param index task index, starts from 0
     * @throws OrganizerException if the task does not exist
     */
     public void markTaskDone(int index) throws OrganizerException{
         checkTaskIndex(index);
         tasks.set(index, tasks.get(index).withDone(true));
     }
     
     /**
     * Assigns a contact to a task. Replaces the old contact if there was one.
     *
     * @param taskIndex task index, starts from 0
     * @param contactIndex contact index, starts from 0
     * @throws OrganizerException if the task or contact does not exist
     */
     public void assignContact(int taskIndex, int contactIndex) throws
       OrganizerException{
          checkTaskIndex(taskIndex);
          checkContactsIndex(contactIndex);
        tasks.set(taskIndex, tasks.get(taskIndex).withContact(contacts.get(contactIndex)));
     
     }
      /**
     * Takes the contact off a task. The contact stays on the contact list.
     *
     * @param taskIndex task index, starts from 0
     * @throws OrganizerException if the task does not exist
     */
     public void unassignContact(int taskIndex) throws OrganizerException{
     checkTaskIndex(taskIndex);
    tasks.set(taskIndex, tasks.get(taskIndex).withContact(null));

     }
     
     /**
     * Sets a deadline for a task. Replaces the old one if there was one.
     *
     * @param taskIndex task index, starts from 0
     * @param deadline new deadline, cannot be in the past
     * @throws OrganizerException if the task does not exist or the date is wrong
     */
     public void setTaskDeadline(int taskIndex, LocalDate deadline) throws 
        OrganizerException{
        checkTaskIndex(taskIndex);
        if (deadline == null || deadline.isBefore(LocalDate.now())) {
         throw new OrganizerException("Deadline cannot be empty or in the past.");
        }
       tasks.set(taskIndex, tasks.get(taskIndex).withDeadline(deadline));
        
        }
     
     
     /**
     * Gets the tasks as a read-only copy, so the list can only be changed through this class.
     *
     * @return copy of the task list
     */
     public List<Task> getTasks() {
         return List.copyOf(tasks);
     }
   
     /**
     * Adds a contact to the list.
     *
     * @param name name, cannot be empty
     * @param email email like name@domain.com
     * @param phone 9 to 15 digits, can start with "+"
     * @throws OrganizerException if some data is wrong
     */
     public void addContact( String name, String email, String phone) throws
             OrganizerException{
        if(name == null || name.isBlank()) {
            throw new OrganizerException("Contact name cannot be empty.");
        }
        if(email == null || !email.trim().matches(emailPattern)) {
        throw new OrganizerException("Email must look like name@domain.com.");
        }
        if(phone == null || !phone.trim().matches(phonePattern)){
        throw new OrganizerException("Phone must have 9 to 15 digits (\"+\" at "
                + "the start is allowed).");
        }
        contacts.add(new Contact(name.trim(), email.trim(),phone.trim()));
     }
     
     /**
     * Removes a contact. Tasks that used it stay, but lose the contact.
     *
     * @param index contact index, starts from 0
     * @throws OrganizerException if the contact does not exist
     */
     
     //Stream
     public void removeContact(int index) throws OrganizerException {
       checkContactsIndex(index);
              Contact removed = contacts.remove(index);
       tasks = new ArrayList<>(tasks.stream()
               .map(task -> removed.equals(task.contact()) ? task.withContact(null) : task)
               .toList());
     }
     
     /**
     * Counts the tasks that are done.
     *
     * @return number of done tasks
     */
     // Stream
     public long countDoneTasks() {
         return tasks.stream()
                 .filter(task -> task.done())
                 .count();
     }
     
     /**
     * Gets the names of all contacts, in the same order as the contacts.
     *
     * @return list of names
     */
     public List<String> getContactNames() {
         return contacts.stream()
                 .map(contact -> contact.name())
                 .toList();
     }
     
     
     
     
     /**
     * Gets the contacts as a read-only copy.
     *
     * @return copy of the contact list
     */
     public List<Contact> getContacts() {
      return List.copyOf(contacts);
     }
     
     /**
     * Checks the contact index.
     *
     * @param index contact index, starts from 0
     * @throws OrganizerException if the contact does not exist
     */
     private void checkContactsIndex(int index) throws OrganizerException{
         if (index < 0 || index >= contacts.size()){
         throw new OrganizerException("Contacts doesn`t exist");
         }
         
     }
      /**
     * Checks the task index.
     *
     * @param index task index, starts from 0
     * @throws OrganizerException if the task does not exist
     */
    private void checkTaskIndex(int index) throws OrganizerException{
        if (index < 0 || index >= tasks.size()) {
        throw new OrganizerException("Task doesn`t exist.");
        }
     
     }
   
}
