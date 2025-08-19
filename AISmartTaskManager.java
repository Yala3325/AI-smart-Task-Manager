import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class AISmartTaskManager {

    private JFrame frame;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextArea assistantOutput;
    private Random random;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AISmartTaskManager().createAndShowGUI());
    }

    public void createAndShowGUI() {
        random = new Random();
        frame = new JFrame("🤖 AI Smart Task Manager (Swing)");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(950, 600);
        frame.setLayout(new BorderLayout());

        // Table
        String[] columns = {"Title", "Description", "Priority"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        JScrollPane tableScroll = new JScrollPane(table);

        // Input Panel
        JPanel inputPanel = new JPanel();
        JTextField titleInput = new JTextField(10);
        JTextField descInput = new JTextField(10);
        JComboBox<String> priorityInput = new JComboBox<>(new String[]{"High", "Medium", "Low"});

        JButton addButton = new JButton("Add Task");
        JButton deleteButton = new JButton("Delete Task");
        JButton clearButton = new JButton("Clear All Tasks");
        JButton aiAddButton = new JButton("AI Add Task");

        inputPanel.add(new JLabel("Title:"));
        inputPanel.add(titleInput);
        inputPanel.add(new JLabel("Description:"));
        inputPanel.add(descInput);
        inputPanel.add(new JLabel("Priority:"));
        inputPanel.add(priorityInput);
        inputPanel.add(addButton);
        inputPanel.add(deleteButton);
        inputPanel.add(clearButton);
        inputPanel.add(aiAddButton);

        // Assistant Panel
        assistantOutput = new JTextArea(10, 50);
        assistantOutput.setEditable(false);
        JScrollPane assistantScroll = new JScrollPane(assistantOutput);

        frame.add(tableScroll, BorderLayout.CENTER);
        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(new JLabel("🤖 AI Assistant:"), BorderLayout.WEST);
        frame.add(assistantScroll, BorderLayout.SOUTH);

        // Button actions
        addButton.addActionListener(e -> manualAdd(titleInput, descInput, priorityInput));
        deleteButton.addActionListener(e -> deleteSelectedTask());
        clearButton.addActionListener(e -> clearAllTasks());
        aiAddButton.addActionListener(e -> aiAddTask());

        frame.setVisible(true);
    }

    private void manualAdd(JTextField titleInput, JTextField descInput, JComboBox<String> priorityInput) {
        String title = titleInput.getText();
        String desc = descInput.getText();
        String priority = (String) priorityInput.getSelectedItem();

        if (!title.isEmpty() && priority != null) {
            tableModel.addRow(new Object[]{title, desc, priority});
            assistantOutput.append("✅ AI: Task added → " + title + "\n");
            showAdvice();
            titleInput.setText("");
            descInput.setText("");
            priorityInput.setSelectedIndex(-1);
        } else {
            JOptionPane.showMessageDialog(frame, "Title and Priority required!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteSelectedTask() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            String task = (String) tableModel.getValueAt(selectedRow, 0);
            tableModel.removeRow(selectedRow);
            assistantOutput.append("🗑️ AI: Task deleted → " + task + "\n");
            showAdvice();
        } else {
            JOptionPane.showMessageDialog(frame, "Select a task to delete.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearAllTasks() {
        tableModel.setRowCount(0);
        assistantOutput.append("⚡ AI: All tasks cleared!\n");
        showAdvice();
    }

    // AI automatically adds a task
    private void aiAddTask() {
        String[] titles = {"Morning Exercise", "Read Book", "Check Emails", "Meditation", "Plan Day", "Quick Walk"};
        String[] descs = {"Daily routine", "Self improvement", "Work task", "Relaxing", "Organize schedule", "Health activity"};
        String[] priorities = {"High", "Medium", "Low"};

        String title = titles[random.nextInt(titles.length)];
        String desc = descs[random.nextInt(descs.length)];
        String priority = priorities[random.nextInt(priorities.length)];

        tableModel.addRow(new Object[]{title, desc, priority});
        assistantOutput.append("🤖 AI Auto-added task → " + title + " (" + priority + ")\n");
        showAdvice();
    }

    // AI advice
    private void showAdvice() {
        int highCount = 0;
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            if ("High".equals(tableModel.getValueAt(i, 2))) highCount++;
        }

        if (highCount > 3) {
            assistantOutput.append("⚠️ Warning: Too many high-priority tasks!\n");
        }

        boolean hasExercise = false;
        boolean hasBreak = false;
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String title = ((String) tableModel.getValueAt(i, 0)).toLowerCase();
            if (title.contains("exercise")) hasExercise = true;
            if (title.contains("break") || title.contains("rest")) hasBreak = true;
        }

        if (!hasExercise) assistantOutput.append("🏃 Suggestion: Add an exercise task.\n");
        if (!hasBreak) assistantOutput.append("☕ Suggestion: Take small breaks.\n");

        String[] tips = {"🌟 Stay consistent.", "🥤 Drink water.", "📅 Plan your day.", "🎯 Focus on one task.", "💤 Don’t forget rest!"};
        assistantOutput.append(tips[random.nextInt(tips.length)] + "\n");
    }
}

