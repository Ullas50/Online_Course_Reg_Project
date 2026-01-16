import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Yearly extends JFrame {

    private Container c;
    private ImageIcon icon;
    private JLabel label1, imgLabel;
    private Font f1, f2, f3;
    private ImageIcon logo;
    private JButton btn1, btn2, btn3, nBtn;
    private Cursor cursor;
    private JRadioButton course1, course2, course3, course4, course5;
    private ButtonGroup jButtonGroup;
    private int course = 0;

    Yearly() {
        // Frame Layout
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Creative Academy");
        this.setSize(900, 450);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        c = this.getContentPane();
        c.setLayout(null);
        c.setBackground(Color.decode("#CCE5FF"));
        // Icon
        icon = new ImageIcon(getClass().getResource("/Photo/Icon.png"));
        this.setIconImage(icon.getImage());

        // Logo
        logo = new ImageIcon(getClass().getResource("/Photo/Logo.png"));
        imgLabel = new JLabel(logo);
        imgLabel.setBounds(30, 50, logo.getIconWidth(), logo.getIconHeight());
        c.add(imgLabel);

        // Fonts
        f1 = new Font("Segoe UI Black", Font.PLAIN, 35);
        f2 = new Font("Segoe UI Semibold", Font.PLAIN, 20);
        f3 = new Font("Segoe UI Black", Font.PLAIN, 25);

        // Cursor for JButtons and Radio Buttons
        cursor = new Cursor(Cursor.HAND_CURSOR);

        // Title
        label1 = new JLabel();
        label1.setText("Which COURSE");
        label1.setBounds(430, 25, 500, 50);
        label1.setFont(f1);
        c.add(label1);

        label1 = new JLabel();
        label1.setText("Do You Want to Buy?");
        label1.setBounds(430, 60, 500, 50);
        label1.setFont(f1);
        c.add(label1);

        // Country JButtons
        course1 = new JRadioButton("English");
        course1.setBounds(460, 100, 200, 50);
        course1.setFont(f2);
        course1.setBackground(Color.decode("#F2F2F2"));
        course1.setCursor(cursor);
        c.add(course1);

        course2 = new JRadioButton("Physics");
        course2.setBounds(460, 140, 200, 50);
        course2.setFont(f2);
        course2.setBackground(Color.decode("#F2F2F2"));
        course2.setCursor(cursor);
        c.add(course2);

        course3 = new JRadioButton("Chemistry");
        course3.setBounds(460, 180, 200, 50);
        course3.setFont(f2);
        course3.setBackground(Color.decode("#F2F2F2"));
        course3.setCursor(cursor);
        c.add(course3);

        course4 = new JRadioButton("Mathematics");
        course4.setBounds(460, 220, 200, 50);
        course4.setFont(f2);
        course4.setBackground(Color.decode("#F2F2F2"));
        course4.setCursor(cursor);
        c.add(course4);

        course5 = new JRadioButton("ICT");
        course5.setBounds(460, 260, 200, 50);
        course5.setFont(f2);
        course5.setBackground(Color.decode("#F2F2F2"));
        course5.setCursor(cursor);
        c.add(course5);

        // To Group JButtons
        jButtonGroup = new ButtonGroup();
        jButtonGroup.add(course1);
        jButtonGroup.add(course2);
        jButtonGroup.add(course3);
        jButtonGroup.add(course4);
        jButtonGroup.add(course5);

        btn1 = new JButton("Exit");
        btn1.setBounds(90, 325, 215, 50);
        btn1.setFont(f3);
        btn1.setCursor(cursor);
        btn1.setForeground(Color.WHITE);
        btn1.setBackground(Color.decode("#C00000"));
        c.add(btn1);

        btn2 = new JButton("Back");
        btn2.setBounds(340, 325, 215, 50);
        btn2.setFont(f3);
        btn2.setCursor(cursor);
        btn2.setForeground(Color.WHITE);
        btn2.setBackground(Color.decode("#2E75B6"));
        c.add(btn2);

        btn3 = new JButton("Next");
        btn3.setBounds(590, 325, 215, 50);
        btn3.setFont(f3);
        btn3.setCursor(cursor);
        btn3.setForeground(Color.WHITE);
        btn3.setBackground(Color.decode("#2E75B6"));
        c.add(btn3);

        nBtn = new JButton("");
        nBtn.setBounds(0, 0, 0, 0);
        c.add(nBtn);

        Handler handler = new Handler();
        course1.addActionListener(handler);
        course2.addActionListener(handler);
        course3.addActionListener(handler);
        course4.addActionListener(handler);
        course5.addActionListener(handler);

        // Action Listener for JButtons
        // Exit Button
        btn1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                System.exit(0);
            }
        });

        // Back Button
        btn2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                DefPackTypes frame = new DefPackTypes();
                frame.setVisible(true);
                setVisible(false);
            }
        });

        // Next Button
        btn3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                if (course == 1) {
                    setVisible(false);
                    Yearlypack frame = new Yearlypack();
                    frame.setVisible(true);
                } else if (course == 2) {
                    setVisible(false);
                    Yearlypack frame = new Yearlypack();
                    frame.setVisible(true);
                } else if (course == 3) {
                    setVisible(false);
                    Yearlypack frame = new Yearlypack();
                    frame.setVisible(true);
                } else if (course == 4) {
                    setVisible(false);
                    Yearlypack frame = new Yearlypack();
                    frame.setVisible(true);
                } else if (course == 5) {
                    setVisible(false);
                    Yearlypack frame = new Yearlypack();
                    frame.setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null, "Please select Course.", "Warning!!!",
                            JOptionPane.WARNING_MESSAGE);
                }
            }
        });
    }

    class Handler implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {

            if (e.getSource() == course1) {
                course = 1;
            } else if (e.getSource() == course2) {
                course = 2;
            } else if (e.getSource() == course3) {
                course = 3;
            } else if (e.getSource() == course4) {
                course = 4;
            } else if (e.getSource() == course5) {
                course = 5;
            }
        }
    }

    public static void main(String[] args) {

        Yearly frame = new Yearly();
        frame.setVisible(true);
    }
}
