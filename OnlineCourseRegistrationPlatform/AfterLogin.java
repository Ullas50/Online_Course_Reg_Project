import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.nio.file.Files;
import java.nio.file.Paths;

public class AfterLogin extends JFrame {

    private Container c;
    private ImageIcon icon;
    private JLabel label1;
    private Font f1, f2, f3;
    private JScrollPane scroll;
    private JTable table;
    private DefaultTableModel model;
    private JButton btn1, btn2, nBtn;
    private Cursor cursor;
    private String loggedInUser;

    AfterLogin(String loggedInUser) {
        this.loggedInUser = loggedInUser;

        // Frame Layout
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Creative Academy - Welcome " + loggedInUser);
        this.setSize(900, 450);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        c = this.getContentPane();
        c.setLayout(null);
        c.setBackground(Color.decode("#CCE5FF"));

        // Icon
        icon = new ImageIcon(getClass().getResource("/Photo/Icon.png"));
        this.setIconImage(icon.getImage());

        // Fonts
        f1 = new Font("Segoe UI Black", Font.BOLD, 40);
        f2 = new Font("Segoe UI", Font.PLAIN, 22);
        f3 = new Font("Segoe UI", Font.PLAIN, 25);

        // Title
        label1 = new JLabel();
        label1.setText("Welcome, " + loggedInUser + "!");
        label1.setBounds(250, 30, 600, 50);
        label1.setFont(f1);
        c.add(label1);

        // JTable Layout
        table = new JTable();
        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{"User Name", "Password", "Email", "Purchased Packs", "Trans ID", "Date and Time"});

        table.setModel(model);

        scroll = new JScrollPane(table);
        scroll.setBounds(50, 100, 800, 200);
        c.add(scroll);

        // Cursor for JButtons
        cursor = new Cursor(Cursor.HAND_CURSOR);

        // JButtons
        btn1 = new JButton("Logout");
        btn1.setBounds(90, 325, 215, 50);
        btn1.setFont(f2);
        btn1.setCursor(cursor);
        btn1.setForeground(Color.WHITE);
        btn1.setBackground(Color.decode("#C00000"));
        c.add(btn1);

        btn2 = new JButton("Exit");
        btn2.setBounds(590, 325, 215, 50);
        btn2.setFont(f2);
        btn2.setCursor(cursor);
        btn2.setForeground(Color.WHITE);
        btn2.setBackground(Color.decode("#2E75B6"));
        c.add(btn2);

        nBtn = new JButton("");
        nBtn.setBounds(0, 0, 0, 0);
        c.add(nBtn);

        // Logout Button
        btn1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                setVisible(false);
                Login frame = new Login();
                frame.setVisible(true);
            }
        });

        // Exit Button
        btn2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                System.exit(0);
            }
        });

        // Load user-specific data into the table
        loadUserData(loggedInUser);
    }

    // Method to load user-specific data into the table
    private void loadUserData(String loggedInUserName) {
        try {
            model.setRowCount(0); // Clear existing data

            for (int i = 0; i < Files.readAllLines(Paths.get(".\\Data\\user_data.txt")).size(); i++) {
                String line = Files.readAllLines(Paths.get(".\\Data\\user_data.txt")).get(i);
                if (line.contains("User Name : " + loggedInUserName)) {
                    String[] rowData = new String[6];
                    for (int j = 0; j < 6; j++) {
                        rowData[j] = Files.readAllLines(Paths.get(".\\Data\\user_data.txt")).get(i + j).split(":")[1].trim();
                    }
                    model.addRow(rowData);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        AfterLogin frame = new AfterLogin("TestUser");
        frame.setVisible(true);
    }
}
