package ui;

import java.awt.*;
import javax.swing.*;
import auth.Auth;

public class SignupUI extends JFrame {
	
	private static final long serialVersionUID = 1L;

	public SignupUI() {

	    setTitle("Signup");
	    setSize(1000,800);
	    setLayout(new BorderLayout());

	    // 🌸 Full Screen Background Image
	    ImageIcon icon = new ImageIcon(getClass().getResource("/images/bg1.jpg"));
	    Image img = icon.getImage();
	    Image scaledImg = img.getScaledInstance(1000, 800, Image.SCALE_SMOOTH);

	    JLabel background = new JLabel(new ImageIcon(scaledImg));
	    background.setLayout(new GridBagLayout());
	    setContentPane(background);

	    // Fields
	    JTextField firstName = new JTextField(15);
	    JTextField lastName = new JTextField(15);
	    JTextField email = new JTextField(15);
	    JPasswordField pass = new JPasswordField(15);

	    JButton toggle = new JButton("👁");

	    toggle.setFocusPainted(false);
	    toggle.setBorder(null);
	    toggle.setContentAreaFilled(false);
	    
	    toggle.setCursor(new Cursor(Cursor.HAND_CURSOR));
	    toggle.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 14));
	    
	    toggle.addActionListener(e -> {
	        if (pass.getEchoChar() == '\u0000') {
	            pass.setEchoChar('•');
	        } else {
	            pass.setEchoChar((char) 0);
	        }
	    });

	    JPanel passPanel = new JPanel(new BorderLayout());
	    passPanel.add(pass, BorderLayout.CENTER);
	    passPanel.add(toggle, BorderLayout.EAST);

	    JButton signup = new JButton("Create");
	    JButton back = new JButton("Back");

	    // 💜 Center Panel (same as login)
	    JPanel panel = new JPanel();
	    panel.setLayout(new GridLayout(5,2,10,10));
	    panel.setBackground(new Color(255, 240, 250, 200)); // soft pink glass
	    panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

	   
	    
	    panel.add(new JLabel("First Name"));
	    panel.add(firstName);

	    panel.add(new JLabel("Last Name"));
	    panel.add(lastName);

	    panel.add(new JLabel("Email"));
	    panel.add(email);

	    panel.add(new JLabel("Password"));
	    panel.add(passPanel);

	    panel.add(signup);
	    panel.add(back);

	    // Center alignment
	    background.add(panel, new GridBagConstraints());

	    // Actions
	    signup.addActionListener(e -> {
	        auth.Auth.signup(
	            firstName.getText(),
	            lastName.getText(),
	            email.getText(),
	            new String(pass.getPassword())
	        );

	        JOptionPane.showMessageDialog(this, "Account Created!");
	    });

	    back.addActionListener(e -> {
	        new LoginUI();
	        dispose();
	    });

	    setVisible(true);
	}
}