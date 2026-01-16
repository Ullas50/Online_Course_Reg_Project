import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

  //Frame Setup: Configures the main properties of the JFrame (window size, title, layout).

public class Welcome extends JFrame {
	

 // Container for components   : Manages the container and adds various Swing components (labels, buttons, etc.) to create the GUI.
 
    private Container c;
    private ImageIcon icon, welcome;
    private JLabel imgLabel, backgroundLabel, titleLabel;  // Added titleLabel
    private Font f1;
    private JButton btn1, btn2, btn3, nBtn;
    private Cursor cursor;

    Welcome() {
        // Frame Layout
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Creative Academy");
        this.setBounds(400, 100, 1100, 700);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
		
  // Container Setup
  
        c = this.getContentPane();
        c.setLayout(null);
      c.setBackground(Color.decode("#CCE5FF"));
	
	// Icons and Labels: Loads and displays icons and labels for the frame.

        // Icon 
        icon = new ImageIcon(getClass().getResource("/Photo/Icon.png"));
        this.setIconImage(icon.getImage());

        // Welcome Image
        welcome = new ImageIcon(getClass().getResource("/Photo/welcome1.png"));
        imgLabel = new JLabel(welcome);
        imgLabel.setBounds(230, 100, welcome.getIconWidth(), welcome.getIconHeight());
        c.add(imgLabel);

        // Title Label
        titleLabel = new JLabel("CREATIVE ACADEMY"); // object create 

        titleLabel.setFont(new Font("ALGERIAN", Font.BOLD, 30));
        titleLabel.setForeground(Color.decode("#330066"));
        titleLabel.setBounds(400, 30, 400, 40); // x,y,widht,height 
        c.add(titleLabel);
		
// Fonts and Buttons: Defines fonts and creates buttons with specific styles.

        // Fonts
        f1 = new Font("Segoe UI Black", Font.BOLD, 25);

        // Cursor for JButtons
        cursor = new Cursor(Cursor.HAND_CURSOR);

        // JButtons
        btn1 = new JButton("Exit");
        btn1.setBounds(130, 550, 200, 60);
        btn1.setFont(f1);
        btn1.setCursor(cursor);
        btn1.setForeground(Color.WHITE);
        btn1.setBackground(Color.decode("#C00000"));
        c.add(btn1);
		

        btn2 = new JButton("Helpline");
        btn2.setBounds(420, 550, 200, 60);
        btn2.setFont(f1);
        btn2.setCursor(cursor);
        btn2.setForeground(Color.WHITE);
        btn2.setBackground(Color.decode("#006400"));
        c.add(btn2);
		
		
        btn3 = new JButton("Next");
        btn3.setBounds(700, 550, 200, 60);
        btn3.setFont(f1);
        btn3.setCursor(cursor);
        btn3.setForeground(Color.WHITE);
        btn3.setBackground(Color.decode("#2E75B6"));
        c.add(btn3);

//nBtn (invisible button) : This button doesn't have any visible content or impact on the user interface but might be used for specific functionalities or future enhancements in the code. It essentially acts as a placeholder or unused component at the moment.

        nBtn = new JButton("");
        nBtn.setBounds(0, 0, 0, 0);
        c.add(nBtn);

  // Action Listener for JButtons . Action Listeners: Sets up action listeners for buttons to handle user interactions.
		
        // Exit Button Action: Closes the application when the "Exit" button is clicked.
		
        btn1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                System.exit(0);
            }
        });

       //Helpline Button Action: Displays a helpline message using a JOptionPane when the 

 btn2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
               
				
				JOptionPane.showMessageDialog(null, "Call +880997653648", "Helpline!",
                            JOptionPane.INFORMATION_MESSAGE);
            }
        });



       // Next Button Action: Hides the current frame and shows a new frame (Home) when the "Next" button is clicked.
	   
        btn3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                setVisible(false);
                Home frame = new Home();
                frame.setVisible(true);
            }
        });
    }
	
// Main method to create and display the Welcome frame . Main Method: Creates an instance of the Welcome frame and makes it visible when the program is executed.

    public static void main(String[] args) {
        Welcome frame = new Welcome();
        frame.setVisible(true);
    }
}
