import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GUI implements ActionListener {

    static int count = 0;

    JFrame frame;
    JPanel panel;
    JLabel label;
    JButton button;

    public GUI() {
        frame = new JFrame("Cookie Crash");
        button = new JButton("Click Me");
        panel = new JPanel();
        label = new JLabel("Cookies: 0");


        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                count++;
                label.setText("Cookies: " + count);
            }
        });

        panel.setBorder(BorderFactory.createEmptyBorder(100,100,100,100));
        panel.setLayout(new GridLayout(10,10));
        panel.setBackground(Color.GRAY);
        panel.add(button);
        panel.add(label);


        frame.add(panel,BorderLayout.CENTER);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(10,10));
        frame.add(label);
        frame.add(button);
        frame.setSize(250, 250);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}