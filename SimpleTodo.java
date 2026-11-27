import javax.swing.*;
import java.awt.*;

public class SimpleTodo extends JFrame {

    DefaultListModel<String> model = new DefaultListModel<>();
    JList<String> list = new JList<>(model);
    JTextField input = new JTextField(15);
    JLabel count = new JLabel("Pending: 0  Completed: 0");

    public SimpleTodo() {
        setTitle("To-Do List");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JButton add = new JButton("Add");
        JButton done = new JButton("Complete");
        JButton delete = new JButton("Delete");
        JButton clear = new JButton("Clear All");

        JPanel top = new JPanel();
        top.add(input);
        top.add(add);

        JPanel bottom = new JPanel();
        bottom.add(done);
        bottom.add(delete);
        bottom.add(clear);
        bottom.add(count);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(list), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        // Add a task
        add.addActionListener(e -> {
            String task = input.getText().trim();
            if (!task.isEmpty()) {
                model.addElement(task);
                input.setText("");
                updateCount();
            }
        });

        // Mark selected task as completed
        done.addActionListener(e -> {
            int i = list.getSelectedIndex();
            if (i != -1 && !model.get(i).startsWith("[Done]")) {
                model.set(i, "[Done] " + model.get(i));
                updateCount();
            }
        });

        // Delete selected task
        delete.addActionListener(e -> {
            int i = list.getSelectedIndex();
            if (i != -1) {
                model.remove(i);
                updateCount();
            }
        });

        // Clear all tasks
        clear.addActionListener(e -> {
            model.clear();
            updateCount();
        });
    }

    // Count pending and completed tasks
    void updateCount() {
        int completed = 0;
        for (int i = 0; i < model.size(); i++) {
            if (model.get(i).startsWith("[Done]")) {
                completed++;
            }
        }
        count.setText("Pending: " + (model.size() - completed) + "  Completed: " + completed);
    }

    public static void main(String[] args) {
        new SimpleTodo().setVisible(true);
    }
}
