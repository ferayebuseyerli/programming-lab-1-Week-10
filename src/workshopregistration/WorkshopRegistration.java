
package workshopregistration;
import javax.swing.*;
import java.awt.event.ActionListener;

public class WorkshopRegistration {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Workshop registration");
        JPanel panel = new JPanel();

        String[] names = {"Robotics", "Design", "Coding"};
        int[] prices = {150, 100, 120};

        JTextField nameField = new JTextField(15);

        JComboBox<String> workshop = new JComboBox<>(new String[]{
            "Robotics - 150 TL", "Design - 100 TL", "Coding - 120 TL"});
        workshop.setSelectedIndex(-1);

        JRadioButton morning = new JRadioButton("Morning");
        JRadioButton afternoon = new JRadioButton("Afternoon");
        ButtonGroup session = new ButtonGroup();
        session.add(morning);
        session.add(afternoon);

        JCheckBox kit = new JCheckBox("Materials kit (+30 TL)");
        JLabel total = new JLabel("0 TL");
        JLabel warning = new JLabel(" ");
        JTextArea summary = new JTextArea(6, 25);
        summary.setEditable(false);

        JButton confirm = new JButton("Confirm");
        JButton clear = new JButton("Clear");

       
        ActionListener feeListener = e -> {
            int i = workshop.getSelectedIndex();
            if (i < 0) {
                total.setText("0 TL");
            } else {
                int fee = prices[i];
                if (kit.isSelected()) {
                    fee += 30;
                }
                total.setText(fee + " TL");
            }
        };
        workshop.addActionListener(feeListener);
        kit.addActionListener(feeListener);

        
        confirm.addActionListener(e -> {
            String name = nameField.getText().trim();
            int i = workshop.getSelectedIndex();

            if (name.isEmpty()) {
                warning.setText("Enter the participant name.");
            } else if (i < 0) {
                warning.setText("Select a workshop.");
            } else if (!morning.isSelected() && !afternoon.isSelected()) {
                warning.setText("Select a session.");
            } else {
                warning.setText(" ");
                String s = morning.isSelected() ? "Morning" : "Afternoon";
                summary.setText("Name: " + name + "\n"
                    + "Workshop: " + names[i] + "\n"
                    + "Session: " + s + "\n"
                    + "Materials kit: " + (kit.isSelected() ? "Yes" : "No") + "\n"
                    + "Total fee: " + total.getText());
            }
        });

        
        clear.addActionListener(e -> {
            nameField.setText("");
            workshop.setSelectedIndex(-1);
            session.clearSelection();
            kit.setSelected(false);
            warning.setText(" ");
            summary.setText("");
            total.setText("0 TL");
        });

        panel.add(new JLabel("Participant name")); panel.add(nameField);
        panel.add(new JLabel("Workshop")); panel.add(workshop);
        panel.add(new JLabel("Session")); panel.add(morning); panel.add(afternoon);
        panel.add(kit);
        panel.add(new JLabel("Total fee")); panel.add(total);
        panel.add(confirm); panel.add(clear);
        panel.add(warning);
        panel.add(new JLabel("Registration summary"));
        panel.add(new JScrollPane(summary));

        frame.add(panel);
        frame.setSize(360, 420);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
