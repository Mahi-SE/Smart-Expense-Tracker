package ui;

import java.awt.*;
import java.awt.event.ActionListener;
import javax.swing.*;
import auth.Auth;

public class LoginUI extends JFrame {
	private static final long serialVersionUID = 1L;

	public LoginUI() {
	    setTitle("Login");
	    setSize(1000,800);
	    setLayout(new BorderLayout());

	    // 🌸 Background Image
	    ImageIcon icon = new ImageIcon(getClass().getResource("/images/bg.jpg"));

	 // Scale image to full screen
	 Image img = icon.getImage();
	 Image scaledImg = img.getScaledInstance(1000, 800, Image.SCALE_SMOOTH); // match frame size

	 JLabel background = new JLabel(new ImageIcon(scaledImg));
	 background.setLayout(new GridBagLayout());

	 setContentPane(background);
	    background.setLayout(new GridBagLayout()); // for centering
	    setContentPane(background);

	    JTextField email = new JTextField();
	    JPasswordField pass = new JPasswordField(15);

	 // 👁️ Toggle Button
	 JButton toggle = new JButton("👁");

	 toggle.setFocusPainted(false);
	 toggle.setBorder(null);
	 toggle.setContentAreaFilled(false);
	 
	 toggle.addActionListener(e -> {
		    if (pass.getEchoChar() == '\u0000') {
		        pass.setEchoChar('•'); // hide
		    } else {
		        pass.setEchoChar((char) 0); // show
		    }
		});

	 // Panel to hold password + eye button
	 JPanel passPanel = new JPanel(new BorderLayout());
	 passPanel.add(pass, BorderLayout.CENTER);
	 passPanel.add(toggle, BorderLayout.EAST);
	 
	    JButton login = new JButton("Login");
	    JButton signup = new JButton("Signup");

	    // 💜 Center Panel (Glass style)
	    JPanel centerPanel = new JPanel();
	    centerPanel.setLayout(new GridLayout(3,2,10,10));
	    centerPanel.setBackground(new Color(255, 240, 250, 200)); // semi-transparent pink
	    centerPanel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

	    centerPanel.add(new JLabel("Email"));
	    centerPanel.add(email);

	    centerPanel.add(new JLabel("Password"));
	    centerPanel.add(passPanel);
	    centerPanel.add(login);
	    centerPanel.add(signup);

	    // Center align panel
	    background.add(centerPanel, new GridBagConstraints());

	    // 🔐 Actions (same as before)
	    login.addActionListener(e -> {

	        boolean success = Auth.login(
	            email.getText(), 
	            new String(pass.getPassword())
	        );

	        if (success) {
	            new DashboardUI();  // ✅ ADD HERE
	            dispose();
	        } else {
	            JOptionPane.showMessageDialog(this, "Invalid Login!");
	        }
	    });

	    signup.addActionListener(e -> new SignupUI());

	    setVisible(true);
	}
}