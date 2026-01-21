import java.text.SimpleDateFormat;
import java.util.Calendar;

import javax.swing.JFrame;
import javax.swing.JLabel;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;

public class MyFrame extends JFrame {

    String time;
    SimpleDateFormat dateformat;
    SimpleDateFormat dayformat;
    Calendar calander;
    JLabel label = new JLabel();
    JLabel daylabel;
    String day;

    public MyFrame() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Clock");
        this.setLayout(new FlowLayout());
        this.setSize(500, 350);
        this.setResizable(false);

        label.setForeground(new Color(0x00FF00));
        label.setBackground(Color.BLACK);
        label.setOpaque(true);
        label.setHorizontalAlignment(JLabel.CENTER);
        daylabel = new JLabel();

        this.add(label);
        this.add(daylabel);

        this.setVisible(true);

        start();
    }

    public void start() {
        while (true) {
            dateformat = new SimpleDateFormat("hh:mm:ss a");
            time = dateformat.format(Calendar.getInstance().getTime());
            label.setText(time);
            label.setFont(new Font("Arial", Font.PLAIN, 80));
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Error");
            }
            dayformat = new SimpleDateFormat("E");
            day = dayformat.format(Calendar.getInstance().getTime());

            daylabel.setText(day);
            daylabel.setFont(new Font("Arial", Font.PLAIN, 100));

        }
    }
}