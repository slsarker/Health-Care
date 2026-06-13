package Frames;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.*;

public class Registration extends JFrame implements ActionListener
{
	JLabel userLabel, passLabel, emailLabel, dobLabel, genderLabel,backLabel2, regLabel,hedLabel;
	JTextField userTF, emailTF, dobTF, genderTF;
	JPasswordField passPF;
	JButton regBtn, clearBtn, sigBtn;
	JPanel panel;
	ImageIcon backimg,icon;
	Font f1, f2, f3;
	Color c1, c2;
	
	
	public Registration()
	{   
		super("HEALTH-CARE");
		this.setSize(900,600);
		icon = new ImageIcon("images/icon.png");
		this.setIconImage(icon.getImage());
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);
		
		panel = new JPanel();
		panel.setLayout(null); 

		f1 = new Font("Georgia", Font.BOLD, 30);
		f2 = new Font("Georgia", Font.BOLD, 16);
		f3 = new Font("Segoe Print", Font.PLAIN | Font.BOLD, 16);
		c1 = new Color(0,255,255);
		c2 = new Color(0,19,115);

		hedLabel = new JLabel("HEALTH-CARE");
		hedLabel.setBounds(320,7,400,100);
		hedLabel.setFont(new Font("Cooper Black",Font.BOLD, 35));
		hedLabel.setForeground(new Color(102,0,51));
		panel.add(hedLabel);

		userLabel = new JLabel("Username : ");
		userLabel.setBounds(70, 115, 160, 30);
		userLabel.setFont(f2);
		userLabel.setForeground(c2);
		panel.add(userLabel);
		
		userTF = new JTextField();
		userTF.setBounds(220, 115, 200, 30);
		userTF.setFont(f3);
		panel.add(userTF);
		
		
		
		emailLabel = new JLabel("Email : ");
		emailLabel.setBounds(70, 165, 160, 30);
		emailLabel.setFont(f2);
		emailLabel.setForeground(c2);
		panel.add(emailLabel);
		
		emailTF = new JTextField();
		emailTF.setBounds(220, 165, 200, 30);
		emailTF.setFont(f3);
		panel.add(emailTF);
		
		
		passLabel = new JLabel("Password : ");
		passLabel.setBounds(70, 215, 130, 30);
		passLabel.setFont(f2);
		passLabel.setForeground(c2);
		panel.add(passLabel);
		
		passPF = new JPasswordField();
		passPF.setBounds(220, 215, 200, 30);
		passPF.setFont(f3);
		panel.add(passPF);
		
		dobLabel = new JLabel("Date Of Birth : ");
		dobLabel.setBounds(70, 265, 150, 40);
		dobLabel.setFont(f2);
		dobLabel.setForeground(c2);
		panel.add(dobLabel);
		
        dobTF = new JTextField();
		dobTF.setBounds(220, 265, 200, 30);
		dobTF.setFont(f3);
		panel.add(dobTF);
		
        genderLabel = new JLabel("Gender : ");
		genderLabel.setBounds(70, 315, 100, 30);
		genderLabel.setFont(f2);
		genderLabel.setForeground(c2);
		panel.add(genderLabel);
		
		genderTF = new JTextField();
		genderTF.setBounds(220, 315, 200, 30);
		genderTF.setFont(f3);
		panel.add(genderTF);
		
		
		regBtn = new JButton("Register");
		regBtn.setBounds(330, 380, 120, 30);
		regBtn.setFont(f2);
		regBtn.setBackground(c1);
		regBtn.setForeground(Color.BLACK);
		regBtn.addActionListener(this);
		panel.add(regBtn);
		
		clearBtn = new JButton("Clear");
		clearBtn.setBounds(220, 380, 100, 30);
		clearBtn.setFont(f2);
		clearBtn.setBackground(c1);
		clearBtn.setForeground(Color.BLACK);
		clearBtn.addActionListener(this);
		panel.add(clearBtn);

		regLabel = new JLabel("If have an account? ");
		regLabel.setBounds(90, 430, 230, 30);
		//regLabel.setFont(f2);
		panel.add(regLabel);

		sigBtn = new JButton("Sign In");
		sigBtn.setBounds(220, 430, 110, 30);
		sigBtn.setFont(f2);
		sigBtn.setBackground(c1);
		sigBtn.setForeground(Color.BLACK);
		sigBtn.addActionListener(this);
		panel.add(sigBtn);

		backimg = new ImageIcon("images/reg.jpg");
		backLabel2 = new JLabel(backimg);
		backLabel2.setBounds(0,0,900,600);
		panel.add(backLabel2);
		
		
		
		this.add(panel);
		this.setLocationRelativeTo(null);
		this.setVisible(true);
	}
	
	
	public void actionPerformed(ActionEvent ae)
	{
		String command = ae.getActionCommand();
		
		if(regBtn.getText().equals(command))
		{
			register();
		}
		else if(clearBtn.getText().equals(command))
		{
			clearFields();
		}
		else if(sigBtn.getText().equals(command))
		{
			Login log = new Login();
			log.setVisible(true);
			this.setVisible(false);
		}
	}
	
	
	
	private void register()
	{
		String name = userTF.getText();
		String email = emailTF.getText();
		String password = new String(passPF.getPassword());
		String DOB = dobTF.getText();
		String gender = genderTF.getText();
		
		if(name.isEmpty() || email.isEmpty() || password.isEmpty() || DOB.isEmpty() || gender.isEmpty())
		{
			JOptionPane.showMessageDialog(this, "Please fill all the fields");
			return;
		}
		
		if(isEmailExists(email))
		{
			JOptionPane.showMessageDialog(this, "This email is already taken");
			return;
		}
		
		User newUser = new User(name, email, password, DOB, gender);
		
		try
		{
			FileWriter writer = new FileWriter("Userdata.txt", true);
			writer.write(newUser.getName() + "," + newUser.getEmail() + "," + newUser.getPassword() + "," + newUser.getDOB() + "," + newUser.getGender() + "\n");
			writer.close();
			JOptionPane.showMessageDialog(this, "Registration Successful");
			
			Login log = new Login();
			log.setVisible(true);
			this.setVisible(false);
		}
		catch(IOException ex)
		{
			ex.printStackTrace();
		}
		
	}
	
	
	
	private boolean isEmailExists(String email)
	{
		try
		{
			File file = new File("Userdata.txt");
			if(!file.exists())
			{
				return false;
			}
			
			BufferedReader reader = new BufferedReader(new FileReader(file));
			String line;
			
			while((line = reader.readLine()) != null)
			{
				String[] parts = line.split(",");
				if(parts[1].equals(email))
				{
					reader.close();
					return true;
				}
			}
			reader.close();
		}
		catch(IOException ex)
		{
			ex.printStackTrace();
		}
		return false;
	}
	
	
	
	private void clearFields()
	{
		userTF.setText("");
		emailTF.setText("");
		passPF.setText("");
		dobTF.setText("");
		genderTF.setText("");
	}
}