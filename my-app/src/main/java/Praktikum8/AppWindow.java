package Praktikum8;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class AppWindow extends JFrame {

	private static final long serialVersionUID = 1L;
	private JTextField UsernameField;
	private JPasswordField passwordField;
	private String username="rasyalganteng";
	private String password="123";

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AppWindow frame = new AppWindow();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public AppWindow() {
		getContentPane().setBackground(new Color(128, 255, 255));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		getContentPane().setLayout(null);
		
		JLabel AboGantenk = new JLabel("Username");
		AboGantenk.setBounds(23, 50, 75, 14);
		getContentPane().add(AboGantenk);
		
		UsernameField = new JTextField();
		UsernameField.setBounds(23, 75, 96, 20);
		getContentPane().add(UsernameField);
		UsernameField.setColumns(10);
		
		JLabel lblNewLabel = new JLabel("Password");
		lblNewLabel.setBounds(23, 106, 96, 14);
		getContentPane().add(lblNewLabel);
		
		passwordField = new JPasswordField();
		passwordField.setBounds(23, 131, 96, 20);
		getContentPane().add(passwordField);
		
		JButton LoginButton = new JButton("Login");
		LoginButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				handleLogin();
			}
		});
		LoginButton.setBounds(23, 162, 96, 22);
		getContentPane().add(LoginButton);

	}
	
		private void handleLogin () {
			String inputusername = UsernameField.getText();
			String inputpassword = new String(passwordField.getPassword());
			
			if (username.contentEquals(inputpassword) && password.contentEquals(inputpassword));
			JOptionPane.showMessageDialog(this, "Login berhasil!");
		}
		
		
}