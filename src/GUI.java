import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GUI implements ActionListener {

    Cookies myCookies = new Cookies();

    JFrame frame;
    JPanel panel;
    JLabel label;
    JButton cookieButton;
    JButton upgradeButton;


    public GUI() {

        frame = new JFrame("Cookie Crash");

        cookieButton = new JButton(new ImageIcon("cookie.jpeg"));
        cookieButton.setPreferredSize(new Dimension(100,100));

        upgradeButton = new JButton("Upgrade Cookie");
        upgradeButton.setPreferredSize(new Dimension(200,50));

        panel = new JPanel();
        label = new JLabel("Cookies:" + myCookies.getCount() + " | Cookies Per Click: "
                + myCookies.getCookiesPerClick());

//functionality for cookie button
        cookieButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                myCookies.click();
                updateLabel();
            }
        });

//for upgrade button
upgradeButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        myCookies.upgradeButton();
        updateLabel();
    }
});


        panel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        panel.setBackground(Color.CYAN);
        panel.add(upgradeButton);
        panel.add(cookieButton);
        panel.add(label);


        frame.add(panel,BorderLayout.CENTER);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 600);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }
    private void updateLabel(){
        label.setText("cookies: "+ myCookies.getCount()+
                " | Cookies Per Click: " + myCookies.getCookiesPerClick());
    }
}