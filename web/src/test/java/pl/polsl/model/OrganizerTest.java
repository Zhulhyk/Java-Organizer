package pl.polsl.model;

import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
/**
 * Unit tests of the public methods of {@link Organizer}.
 *
 * @author Yaroslav Zhulzhyk
 * @version 4.0
 */
public class OrganizerTest {
    
     private Organizer organizer;
     
     
     //Creates an organizer with 2 tasks and 1 contact before every test.
      @BeforeEach
      public void setUp() throws OrganizerException {
      organizer = new Organizer();
        organizer.addTask("Buy milk", 3);
        organizer.addTask("Exam", 5);
        organizer.addContact("Jan Kowalski", "jan@mail.pl", "123456789");
      }
      
      // 3 test
      // Tests adding a task with correct data.
      @ParameterizedTest
      @CsvSource({"Buy bread, 2", "Learn Java, 3", "Call mom, 4"})
      public void testAddTaskCorrect(String description, int priority)
            throws OrganizerException {
        organizer.addTask(description, priority);
        List<Task> tasks = organizer.getTasks();
        assertEquals(3, tasks.size());
        assertEquals(description, tasks.get(2).description());
        assertEquals(priority, tasks.get(2).priority());
        assertFalse(tasks.get(2).done());
    }
      
      //Graniczny test 1 - 5  // 2 test
      //Tests adding a task with the lowest and the highest priority.
      @ParameterizedTest
      @ValueSource(ints = {1, 5})
       public void testAddTaskBoundaryPriority(int priority) throws OrganizerException {
        organizer.addTask("Task", priority);
        assertEquals(priority, organizer.getTasks().get(2).priority());
    }
         
       //Tests that spaces around the description are removed.
       @Test
    public void testAddTaskTrimsDescription() throws OrganizerException {
        organizer.addTask("   Read a book   ", 2);
        assertEquals("Read a book", organizer.getTasks().get(2).description());
    }
    
    
   //Tests adding a task with a wrong priority.

    public OrganizerTest() {
    }
    @ParameterizedTest
    @ValueSource(ints = {0, 6, -1, 100})
    public void testAddTaskWrongPriority(int priority) {
        assertThrows(OrganizerException.class,
                () -> organizer.addTask("Task", priority));
        assertEquals(2, organizer.getTasks().size());
    }
    
    
    @ParameterizedTest
    @NullAndEmptySource // 2 test null and ""
    @ValueSource(strings = {"   ", "\t"})
    public void testAddTaskWrongDescription(String description) {
        assertThrows(OrganizerException.class,
                () -> organizer.addTask(description, 3));
    }
    
    
    ///
    
       // ---------- removeTask ----------
    //Test removing the first  task 
    @Test
    public void testRemoveTaskCorrect() throws OrganizerException {
        organizer.removeTask(0);
        assertEquals(1, organizer.getTasks().size());
        assertEquals("Exam", organizer.getTasks().get(0).description());
    }
    
    
    // Tests removing the last task.
    @Test
    public void testRemoveTaskLast() throws OrganizerException {
        organizer.removeTask(1);
        assertEquals("Buy milk", organizer.getTasks().get(0).description());
    }
    
    // Tests removing a task with a wrong index.
    
      @ParameterizedTest
    @ValueSource(ints = {-1, 2, 100})
    public void testRemoveTaskWrongIndex(int index) {
        assertThrows(OrganizerException.class, () -> organizer.removeTask(index));
        assertEquals(2, organizer.getTasks().size());
    }
    
    // ---------- markTaskDone ----------

    
    //Tests marking a task as done.
    @Test
    public void testMarkTaskDoneCorrect() throws OrganizerException {
        organizer.markTaskDone(0);
        assertTrue(organizer.getTasks().get(0).done());
        assertFalse(organizer.getTasks().get(1).done());
    }
    
    //Tests marking the same task as done twice.
    
     @Test
    public void testMarkTaskDoneTwice() throws OrganizerException {
        organizer.markTaskDone(1);
        organizer.markTaskDone(1);
        assertTrue(organizer.getTasks().get(1).done());
    }
    
    //Tests marking a task with a wrong index.
     @ParameterizedTest
    @ValueSource(ints = {-1, 2})
    public void testMarkTaskDoneWrongIndex(int index) {
        assertThrows(OrganizerException.class, () -> organizer.markTaskDone(index));
    }
    
    
    // ---------- assignContact ----------
//Tests assigning a contact to a task.
    
    @Test
    public void testAssignContactCorrect() throws OrganizerException {
        organizer.assignContact(0, 0);
        assertEquals("Jan Kowalski", organizer.getTasks().get(0).contact().name());
        assertNull(organizer.getTasks().get(1).contact());
    }
    
}
