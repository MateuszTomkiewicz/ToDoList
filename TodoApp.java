import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class TodoApp {

    private JPanel mainPanel;
    private JTextField taskInput;
    private JButton addButton;
    private JButton deleteButton;
    private JList<String> taskList;
    private JLabel counterLabel;

    private DefaultListModel<String> listModel;

    public TodoApp() {

        mainPanel = new JPanel(new BorderLayout());

        taskInput = new JTextField();
        addButton = new JButton("Dodaj");
        deleteButton = new JButton("Usuń zaznaczone");

        counterLabel = new JLabel("Zadań: 0");

        listModel = new DefaultListModel<>();
        taskList = new JList<>(listModel);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(taskInput, BorderLayout.CENTER);
        topPanel.add(addButton, BorderLayout.EAST);

        JScrollPane scrollPane = new JScrollPane(taskList);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(counterLabel, BorderLayout.WEST);
        bottomPanel.add(deleteButton, BorderLayout.EAST);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addTask());

        deleteButton.addActionListener(e -> removeTask());

        taskList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                if (e.getClickCount() == 2) {

                    int index = taskList.locationToIndex(e.getPoint());

                    if (index != -1) {
                        listModel.remove(index);
                        updateCounter();
                    }
                }
            }
        });
    }

    private void addTask() {

        String task = taskInput.getText().trim();

        if (task.isEmpty()) {

            JOptionPane.showMessageDialog(
                    null,
                    "Treść zadania nie może być pusta!",
                    "Błąd",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        listModel.addElement(task);

        taskInput.setText("");

        updateCounter();
    }

    private void removeTask() {

        int selectedIndex = taskList.getSelectedIndex();

        if (selectedIndex != -1) {

            listModel.remove(selectedIndex);

            updateCounter();
        }
    }

    private void updateCounter() {

        counterLabel.setText("Zadań: " + listModel.getSize());
    }

    public JPanel getMainPanel() {
        return mainPanel;
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("To-Do List");

        frame.setContentPane(new TodoApp().getMainPanel());

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setSize(400, 300);

        frame.setLocationRelativeTo(null);

        frame.setVisible(true);
    }
}