package pl.polsl.view;

import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import pl.polsl.model.Contact;
import pl.polsl.model.Task;

/**
 * Main window of the program. Made in the NetBeans form designer.
 * Has two tabs: Tasks and Contacts, and a status bar at the bottom.
 *
 * @author Yaroslav Zhulzhyk
 * @version 2.0
 */
public class MainFrame extends javax.swing.JFrame {
    
    /** Creates the window. */
    public MainFrame() {
        initComponents();
        tabs.setMnemonicAt(0, KeyEvent.VK_K);
        tabs.setMnemonicAt(1, KeyEvent.VK_S);
        setLocationRelativeTo(null);
    }

  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tabs = new javax.swing.JTabbedPane();
        taskPanel = new javax.swing.JPanel();
        descriptionLabel = new javax.swing.JLabel();
        priorityLabel = new javax.swing.JLabel();
        descriptionField = new javax.swing.JTextField();
        priorityField = new javax.swing.JTextField();
        addTaskButton = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        taskTable = new javax.swing.JTable();
        removeTaskButton = new javax.swing.JButton();
        markDoneButton = new javax.swing.JButton();
        contactLabel = new javax.swing.JLabel();
        contactCombo = new javax.swing.JComboBox<>();
        assignButton = new javax.swing.JButton();
        unassignButton = new javax.swing.JButton();
        deadlineLabel = new javax.swing.JLabel();
        deadlineField = new javax.swing.JTextField();
        setDeadlineButton = new javax.swing.JButton();
        summaryLabel = new javax.swing.JLabel();
        contactPanel = new javax.swing.JPanel();
        nameLabel = new javax.swing.JLabel();
        emailLabel = new javax.swing.JLabel();
        phoneLabel = new javax.swing.JLabel();
        nameField = new javax.swing.JTextField();
        emailField = new javax.swing.JTextField();
        phoneField = new javax.swing.JTextField();
        addContactButton = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        contactTable = new javax.swing.JTable();
        removeContactButton = new javax.swing.JButton();
        statusLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Organizer");

        descriptionLabel.setDisplayedMnemonic('D');
        descriptionLabel.setFont(new java.awt.Font("sansserif", 0, 24)); // NOI18N
        descriptionLabel.setLabelFor(descriptionField);
        descriptionLabel.setText("Description:");
        descriptionLabel.setToolTipText("What has to be done");

        priorityLabel.setDisplayedMnemonic('P');
        priorityLabel.setFont(new java.awt.Font("sansserif", 0, 24)); // NOI18N
        priorityLabel.setLabelFor(priorityField);
        priorityLabel.setText("Priority 1-5: ");
        priorityLabel.setToolTipText("Number from 1 to 5");

        descriptionField.setToolTipText("What has to be done");

        priorityField.setToolTipText("Number from 1 to 5");

        addTaskButton.setMnemonic('A');
        addTaskButton.setText("Add task");
        addTaskButton.setToolTipText("Add the task from the form");
        addTaskButton.setActionCommand("addTask");

        taskTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "No.", "Description", "Priority", "Deadline", "Done", "Contact"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        taskTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane2.setViewportView(taskTable);
        taskTable.getAccessibleContext().setAccessibleDescription("List of tasks");

        removeTaskButton.setMnemonic('R');
        removeTaskButton.setText("Remove task");
        removeTaskButton.setToolTipText("Remove the selected task");
        removeTaskButton.setActionCommand("removeTask");

        markDoneButton.setMnemonic('M');
        markDoneButton.setText("Mark done");
        markDoneButton.setToolTipText("Mark the selected task as done");
        markDoneButton.setActionCommand("markDone");

        contactLabel.setDisplayedMnemonic('C');
        contactLabel.setLabelFor(contactCombo);
        contactLabel.setText("Contact:");
        contactLabel.setToolTipText("Contact to assign");

        contactCombo.setToolTipText("Contact to assign");

        assignButton.setMnemonic('G');
        assignButton.setText("Assign");
        assignButton.setToolTipText("Assign the chosen contact to the selected task");
        assignButton.setActionCommand("assign");

        unassignButton.setMnemonic('U');
        unassignButton.setText("Unassign");
        unassignButton.setToolTipText("Take the contact off the selected task");
        unassignButton.setActionCommand("unassign");

        deadlineLabel.setDisplayedMnemonic('Y');
        deadlineLabel.setLabelFor(deadlineField);
        deadlineLabel.setText("Deadline (YYYY-MM-DD):");
        deadlineLabel.setToolTipText("Date like 2026-12-01");

        deadlineField.setColumns(10);
        deadlineField.setToolTipText("Date like 2026-12-01");

        setDeadlineButton.setMnemonic('I');
        setDeadlineButton.setText("Set deadline");
        setDeadlineButton.setToolTipText("Set the deadline of the selected task");
        setDeadlineButton.setActionCommand("setDeadline");

        summaryLabel.setText(" ");

        javax.swing.GroupLayout taskPanelLayout = new javax.swing.GroupLayout(taskPanel);
        taskPanel.setLayout(taskPanelLayout);
        taskPanelLayout.setHorizontalGroup(
            taskPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(taskPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(descriptionLabel)
                .addGap(18, 18, 18)
                .addComponent(descriptionField, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
                .addGap(37, 37, 37)
                .addComponent(priorityLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(priorityField, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(54, 54, 54)
                .addComponent(addTaskButton)
                .addGap(252, 252, 252))
            .addComponent(jScrollPane2)
            .addGroup(taskPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(taskPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(taskPanelLayout.createSequentialGroup()
                        .addComponent(removeTaskButton)
                        .addGap(29, 29, 29)
                        .addComponent(markDoneButton, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(contactLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(taskPanelLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(deadlineLabel)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(taskPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(contactCombo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(deadlineField))
                .addGap(34, 34, 34)
                .addGroup(taskPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(setDeadlineButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(assignButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addComponent(unassignButton)
                .addGap(18, 18, 18)
                .addComponent(summaryLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22))
        );
        taskPanelLayout.setVerticalGroup(
            taskPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(taskPanelLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(taskPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(descriptionLabel)
                    .addComponent(descriptionField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(priorityLabel)
                    .addComponent(priorityField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(addTaskButton))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 461, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(taskPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(taskPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(removeTaskButton)
                        .addComponent(markDoneButton))
                    .addGroup(taskPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(contactLabel)
                        .addComponent(contactCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(assignButton)
                        .addComponent(unassignButton)
                        .addComponent(summaryLabel)))
                .addGroup(taskPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(taskPanelLayout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addGroup(taskPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(deadlineLabel)
                            .addComponent(deadlineField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(taskPanelLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(setDeadlineButton)))
                .addGap(41, 41, 41))
        );

        tabs.addTab("Tasks", taskPanel);

        contactPanel.setFont(new java.awt.Font("sansserif", 0, 24)); // NOI18N

        nameLabel.setDisplayedMnemonic('N');
        nameLabel.setFont(new java.awt.Font("sansserif", 0, 24)); // NOI18N
        nameLabel.setLabelFor(nameField);
        nameLabel.setText("Name:");
        nameLabel.setToolTipText("Full name");

        emailLabel.setDisplayedMnemonic('E');
        emailLabel.setFont(new java.awt.Font("sansserif", 0, 24)); // NOI18N
        emailLabel.setLabelFor(emailField);
        emailLabel.setText("Email:");
        emailLabel.setToolTipText("Like name@mail.pl");

        phoneLabel.setDisplayedMnemonic('H');
        phoneLabel.setFont(new java.awt.Font("sansserif", 0, 24)); // NOI18N
        phoneLabel.setLabelFor(phoneField);
        phoneLabel.setText("Phone:");
        phoneLabel.setToolTipText("9 to 15 digits, + allowed");

        nameField.setToolTipText("Full name");

        emailField.setToolTipText("Like name@mail.pl");

        phoneField.setToolTipText("9 to 15 digits, + allowed");

        addContactButton.setMnemonic('O');
        addContactButton.setText("Add contact");
        addContactButton.setToolTipText("Add the contact from the form");
        addContactButton.setActionCommand("addContact");

        contactTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "No.", "Name", "Email", "Phone"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        contactTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane1.setViewportView(contactTable);
        contactTable.getAccessibleContext().setAccessibleDescription("List of contacts");

        removeContactButton.setMnemonic('V');
        removeContactButton.setText("Remove contact");
        removeContactButton.setToolTipText("Remove the selected contact");
        removeContactButton.setActionCommand("removeContact");

        javax.swing.GroupLayout contactPanelLayout = new javax.swing.GroupLayout(contactPanel);
        contactPanel.setLayout(contactPanelLayout);
        contactPanelLayout.setHorizontalGroup(
            contactPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1)
            .addGroup(contactPanelLayout.createSequentialGroup()
                .addGroup(contactPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(contactPanelLayout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addComponent(nameLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(nameField, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(emailLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(emailField, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(phoneLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(phoneField, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(42, 42, 42)
                        .addComponent(addContactButton))
                    .addGroup(contactPanelLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(removeContactButton)))
                .addContainerGap(210, Short.MAX_VALUE))
        );
        contactPanelLayout.setVerticalGroup(
            contactPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contactPanelLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(contactPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(nameLabel)
                    .addComponent(emailLabel)
                    .addComponent(phoneLabel)
                    .addComponent(nameField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(emailField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(phoneField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(addContactButton))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 472, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(removeContactButton)
                .addContainerGap(89, Short.MAX_VALUE))
        );

        tabs.addTab("Contacts", contactPanel);

        statusLabel.setText(" ");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabs)
            .addComponent(statusLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(tabs, javax.swing.GroupLayout.PREFERRED_SIZE, 716, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 43, Short.MAX_VALUE)
                .addComponent(statusLabel)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
 
    
    
    
    /**
     * Gets the typed task description.
     *
     * @return description text
     */
    public String getDescription() {
        return descriptionField.getText();
    }

    /**
     * Gets the typed priority.
     *
     * @return priority as text
     */
    public String getPriority() {
        return priorityField.getText();
    }
     
    /**
     * Sets what happens when any button is clicked.
     * The button is recognized by its action command.
     *
     * @param listener code run on click
     */
   public void addButtonListener(ActionListener listener) {
        addTaskButton.addActionListener(listener);
        removeTaskButton.addActionListener(listener);
        markDoneButton.addActionListener(listener);
        addContactButton.addActionListener(listener);
        removeContactButton.addActionListener(listener);
        assignButton.addActionListener(listener);
        unassignButton.addActionListener(listener);
        setDeadlineButton.addActionListener(listener); 
    }
  
     
    /**
     * Shows the tasks in the table and a short summary under it.
     *
     * @param tasks tasks to show
     */
         public void showTasks(List<Task> tasks) {
        DefaultTableModel tableModel = (DefaultTableModel) taskTable.getModel();
        tableModel.setRowCount(0);
        int doneCount = 0;
        for (int i = 0; i < tasks.size(); i++) {
            Task task = tasks.get(i);
            String deadline = "-";
            if (task.getDeadLine() != null) {
                deadline = task.getDeadLine().toString();
            }
            String contact = "-";
            if (task.getContact() != null) {
                contact = task.getContact().getName();
            }
            String done = "no";
            if (task.isDone()) {
                done = "yes";
                doneCount++;
            }
            tableModel.addRow(new Object[]{i + 1, task.getDescription(),
                task.getPriority(), deadline, done, contact});
        }
        summaryLabel.setText("Tasks: " + tasks.size() + ", done: " + doneCount
                + ", left: " + (tasks.size() - doneCount));
    }
      
    /** Clears the task form. */
       public void clearTaskForm() {
        descriptionField.setText("");
        priorityField.setText("");
        descriptionField.requestFocus();
    }
      
       
    /**
     * Gets the task selected in the table.
     *
     * @return row index, -1 if nothing is selected
     */
    public int getSelectedTask() {
        return taskTable.getSelectedRow();
    }
      
    /**
     * Fills the task form, e.g. with command line parameters.
     *
     * @param description task text
     * @param priority priority as text
     */
      public void setTaskForm(String description, String priority) {
        descriptionField.setText(description);
        priorityField.setText(priority);
    }
      
    /**
     * Fills the contact form and opens the Contacts tab.
     *
     * @param name name
     * @param email email
     * @param phone phone number
     */
         public void setContactForm(String name, String email, String phone) {
        nameField.setText(name);
        emailField.setText(email);
        phoneField.setText(phone);
        tabs.setSelectedIndex(1);
    }
         
    /**
     * Shows a message in the status bar.
     *
     * @param message text to show
     */
    public void showMessage(String message) {
        statusLabel.setText(message);
    }
       
       
       
    /**
     * Shows an error in a dialog.
     *
     * @param message error text
     */
    public void showError(String message) {
        statusLabel.setText(" ");
        JOptionPane.showMessageDialog(this, message, "Error",
        JOptionPane.ERROR_MESSAGE);
    }   
    
    /**
     * Gets the typed contact name.
     *
     * @return name
     */
    public String getContactName() {
        return nameField.getText();
    }
    
    /**
     * Gets the typed email.
     *
     * @return email
     */
    public String getEmail() {
        return emailField.getText();
    }
    /**
     * Gets the typed phone number.
     *
     * @return phone number
     */
    public String getPhone() {
        return phoneField.getText();
    }
       
    /**
     * Gets the contact selected in the contact table.
     *
     * @return row index, -1 if nothing is selected
     */
     public int getSelectedContact() {
        return contactTable.getSelectedRow();
    }
     
    /**
     * Gets the contact chosen in the list on the Tasks tab.
     *
     * @return contact index, -1 if the list is empty
     */
    public int getChosenContact() {
        return contactCombo.getSelectedIndex();
    }
    
    /**
     * Gets the typed deadline.
     *
     * @return deadline as text
     */
    public String getDeadline() {
        return deadlineField.getText();
    }
     
    /** Clears the contact form. */
     public void clearContactForm() {
        nameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        nameField.requestFocus();
    }
       
     
    /**
     * Shows the contacts in the table and in the list on the Tasks tab.
     *
     * @param contacts contacts to show
     */
    public void showContacts(List<Contact> contacts) {
        DefaultTableModel tableModel = (DefaultTableModel) contactTable.getModel();
        tableModel.setRowCount(0);
        contactCombo.removeAllItems();  
        for (int i = 0; i < contacts.size(); i++) {
            Contact contact = contacts.get(i);
            tableModel.addRow(new Object[]{i + 1, contact.getName(),
                contact.getEmail(), contact.getPhone()});
            contactCombo.addItem(contact.getName()); 
        }
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addContactButton;
    private javax.swing.JButton addTaskButton;
    private javax.swing.JButton assignButton;
    private javax.swing.JComboBox<String> contactCombo;
    private javax.swing.JLabel contactLabel;
    private javax.swing.JPanel contactPanel;
    private javax.swing.JTable contactTable;
    private javax.swing.JTextField deadlineField;
    private javax.swing.JLabel deadlineLabel;
    private javax.swing.JTextField descriptionField;
    private javax.swing.JLabel descriptionLabel;
    private javax.swing.JTextField emailField;
    private javax.swing.JLabel emailLabel;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JButton markDoneButton;
    private javax.swing.JTextField nameField;
    private javax.swing.JLabel nameLabel;
    private javax.swing.JTextField phoneField;
    private javax.swing.JLabel phoneLabel;
    private javax.swing.JTextField priorityField;
    private javax.swing.JLabel priorityLabel;
    private javax.swing.JButton removeContactButton;
    private javax.swing.JButton removeTaskButton;
    private javax.swing.JButton setDeadlineButton;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JLabel summaryLabel;
    private javax.swing.JTabbedPane tabs;
    private javax.swing.JPanel taskPanel;
    private javax.swing.JTable taskTable;
    private javax.swing.JButton unassignButton;
    // End of variables declaration//GEN-END:variables
}
