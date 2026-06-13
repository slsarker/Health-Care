package Frames;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.*;

public class Login extends JFrame implements ActionListener {
	JLabel emailLabel, passLabel, regLabel,backLabel2 ,hedLabel;
	JTextField emailTF;
	JPasswordField passPF;
	JButton loginBtn, regBtn;
	JPanel panel;
	ImageIcon backimg,icon;
	Font f1, f2, f3;
	Color c1, c2;
	JCheckBox showPasswordCheckBox;

	public Login() {
		super("HEALTH-CARE");
		this.setSize(900,600);
		icon = new ImageIcon("images/icon.png");
		this.setIconImage(icon.getImage());
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);

		panel = new JPanel();
		panel.setLayout(null);

        
		f1 = new Font("Georgia", Font.BOLD, 30);
		f2 = new Font("Georgia", Font.BOLD, 18);
		f3 = new Font("Segoe Print", Font.PLAIN | Font.BOLD, 16);
		c1 = new Color(0,255,255);
		c2 = new Color(0,19,115);

		hedLabel = new JLabel("HEALTH-CARE");
		hedLabel.setBounds(320,7,400,100);
		hedLabel.setFont(new Font("Cooper Black",Font.BOLD, 35));
		hedLabel.setForeground(new Color(102,0,51));
		panel.add(hedLabel);
			

		emailLabel = new JLabel("Email : ");
		emailLabel.setBounds(70, 115, 160, 30);
		emailLabel.setFont(f2);
		emailLabel.setForeground(Color.BLACK);	
		panel.add(emailLabel);

		emailTF = new JTextField();
		emailTF.setBounds(190, 115, 200, 30);
		emailTF.setFont(f3);
		panel.add(emailTF);

		passLabel = new JLabel("Password : ");
		passLabel.setBounds(70, 165, 160, 30);
		passLabel.setFont(f2);
		passLabel.setForeground(Color.BLACK);
		panel.add(passLabel);

		passPF = new JPasswordField();
		passPF.setBounds(190, 165, 200, 30);
		passPF.setFont(f3);
		//passPF.setEchoChar('*')
		panel.add(passPF);

		showPasswordCheckBox = new JCheckBox("Show Password");
		showPasswordCheckBox.setBounds(400, 165, 120, 15);
		showPasswordCheckBox.setBackground(new Color(0,153,153));
		showPasswordCheckBox.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (showPasswordCheckBox.isSelected()) {
					passPF.setEchoChar((char) 0);
				} else {
					passPF.setEchoChar('*');
				}
			}
		});
		panel.add(showPasswordCheckBox);

		

		loginBtn = new JButton("Login");
		loginBtn.setBounds(190, 225, 100, 30);
		loginBtn.setFont(f2);
		loginBtn.setBackground(c1);
		loginBtn.setForeground(Color.BLACK);
		loginBtn.addActionListener(this);
		panel.add(loginBtn);

		regLabel = new JLabel("Do not have an account? ");
		regLabel.setBounds(50, 300, 230, 30);
		//regLabel.setFont(f2);
		panel.add(regLabel);

		regBtn = new JButton("Register");
		regBtn.setBounds(200, 300, 160, 30);
		regBtn.setFont(f2);
		regBtn.setBackground(c1);
		regBtn.setForeground(Color.BLACK);
		regBtn.addActionListener(this);
		panel.add(regBtn);

		
		backimg = new ImageIcon("images/log.jpg");
		backLabel2 = new JLabel(backimg);
		backLabel2.setBounds(0,0,900,600);
		panel.add(backLabel2);

		this.add(panel);
		this.setLocationRelativeTo(null);
        this.setVisible(true);
	}

	public void actionPerformed(ActionEvent ae) {
		String command = ae.getActionCommand();

		if (loginBtn.getText().equals(command)) {
			login();
		} else if (regBtn.getText().equals(command)) {
			Registration reg = new Registration();
			reg.setVisible(true);
			this.setVisible(false);
		}
	}

	private void login() {
		String email = emailTF.getText();
		String password = new String(passPF.getPassword());
		User user = null;

		try {
			File file = new File("Userdata.txt");
			if (!file.exists()) {
				JOptionPane.showMessageDialog(this, "No user regsitered yet");// txt file jodi creat or exists na kore
																				// then show this
				return;
			}

			BufferedReader reader = new BufferedReader(new FileReader(file));
			String line;
			boolean loggedIn = false;

			while ((line = reader.readLine()) != null) {//jothokhon porjonto pass email match na korbe totokhon porjonto loop cholbe
				String[] parts = line.split(",");
				if (parts[1].equals(email) && parts[2].equals(password)) {
					loggedIn = true;
					user = new User(parts[0], parts[1], parts[2], parts[3], parts[4]);
					break;
				}
			}
			reader.close();

			if (loggedIn) {
				JOptionPane.showMessageDialog(this, "Login successful");
				Menu home = new Menu();
				home.setVisible(true);
				this.setVisible(false);
			}
			else {
				JOptionPane.showMessageDialog(this, "Invalid email or password");
			}
		}
		 catch (IOException ex) {
			ex.printStackTrace();
		}
	}
}