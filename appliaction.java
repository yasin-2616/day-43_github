import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.LocalTime;

public class AlarmClockUI {

    static JLabel timeLabel;
    static JTextField hourField, minuteField, secondField;
    static JLabel statusLabel;
    static LocalTime alarmTime;

    public static void main(String[] args) {

        JFrame frame = new JFrame("3D Alarm Clock");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // Background Panel with Gradient
        JPanel panel = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                Color c1 = new Color(30, 30, 60);
                Color c2 = new Color(70, 130, 180);
                GradientPaint gp = new GradientPaint(0, 0, c1, getWidth(), getHeight(), c2);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panel.setLayout(null);
        panel.setBounds(0, 0, 400, 300);
        frame.add(panel);

        // Time Label (3D style)
        timeLabel = new JLabel();
        timeLabel.setBounds(100, 20, 200, 40);
        timeLabel.setFont(new Font("Arial", Font.BOLD, 24));
        timeLabel.setForeground(Color.WHITE);
        timeLabel.setHorizontalAlignment(JLabel.CENTER);
        timeLabel.setBorder(BorderFactory.createEtchedBorder()); // 3D look
        panel.add(timeLabel);

        // Input Fields
        hourField = createField(50, 100);
        minuteField = createField(150, 100);
        secondField = createField(250, 100);

        panel.add(hourField);
        panel.add(minuteField);
        panel.add(secondField);

        // Set Alarm Button
        JButton setButton = new JButton("Set Alarm");
        setButton.setBounds(120, 150, 150, 40);
        setButton.setBackground(new Color(0, 153, 76));
        setButton.setForeground(Color.WHITE);
        setButton.setFocusPainted(false);
        setButton.setBorder(BorderFactory.createRaisedBevelBorder()); // 3D button

        panel.add(setButton);

        // Status Label
        statusLabel = new JLabel("");
        statusLabel.setBounds(50, 210, 300, 30);
        statusLabel.setForeground(Color.YELLOW);
        statusLabel.setHorizontalAlignment(JLabel.CENTER);
        panel.add(statusLabel);

        // Button Action
        setButton.addActionListener((ActionEvent e) -> {
            int h = Integer.parseInt(hourField.getText());
            int m = Integer.parseInt(minuteField.getText());
            int s = Integer.parseInt(secondField.getText());

            alarmTime = LocalTime.of(h, m, s);
            statusLabel.setText("Alarm set for: " + alarmTime);
        });

        // Timer to update time
        Timer timer = new Timer(1000, e -> {
            LocalTime now = LocalTime.now();
            timeLabel.setText(now.withNano(0).toString());

            if (alarmTime != null &&
                now.getHour() == alarmTime.getHour() &&
                now.getMinute() == alarmTime.getMinute() &&
                now.getSecond() == alarmTime.getSecond()) {

                statusLabel.setText("⏰ Alarm Ringing!");
                Toolkit.getDefaultToolkit().beep();
            }
        });

        timer.start();
        frame.setVisible(true);
    }

    // Styled TextField (3D look)
    static JTextField createField(int x, int y) {
        JTextField field = new JTextField();
        field.setBounds(x, y, 60, 40);
        field.setHorizontalAlignment(JTextField.CENTER);
        field.setFont(new Font("Arial", Font.BOLD, 16));
        field.setBorder(BorderFactory.createBevelBorder(1)); // 3D effect
        return field;
    }
}
