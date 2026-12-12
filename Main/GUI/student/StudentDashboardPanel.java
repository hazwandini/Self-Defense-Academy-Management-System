
package GUI.student;

import javax.swing.*;
import java.awt.*;
import GUI.login.UI_MainMenu;

public class StudentDashboardPanel extends JPanel {

    public StudentDashboardPanel(String studentID) {

        setLayout(new GridBagLayout());

        // Main content panel
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel(
                "Student Dashboard",
                SwingConstants.CENTER
        );
        title.setFont(new Font("Arial", Font.BOLD, 28));

        JLabel welcome = new JLabel(
                "Welcome, " + studentID + "!",
                SwingConstants.CENTER
        );
        welcome.setFont(new Font("Arial", Font.PLAIN, 20));

        JLabel instruction = new JLabel(
                "Use the navigation menu to manage your classes, bookings and payments.",
                SwingConstants.CENTER
        );

        // Center all components horizontally
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);
        instruction.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Add dashboard components
        contentPanel.add(title);
        contentPanel.add(Box.createVerticalStrut(20));

        contentPanel.add(welcome);
        contentPanel.add(Box.createVerticalStrut(15));

        contentPanel.add(instruction);
        contentPanel.add(Box.createVerticalStrut(15));

        // Exit button
        JButton exitButton = new JButton("Exit");
        exitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        exitButton.setPreferredSize(new Dimension(80, 30));
        exitButton.setMaximumSize(new Dimension(80, 30));

        exitButton.addActionListener(e -> {

            UI_MainMenu mainMenu = new UI_MainMenu();
            mainMenu.setLocationRelativeTo(null);
            mainMenu.setVisible(true);

            Window window = SwingUtilities.getWindowAncestor(this);

            if (window != null) {
                window.dispose();
            }
        });

        contentPanel.add(exitButton);

        // Place the entire content panel in the center
        add(contentPanel);
    }
}
