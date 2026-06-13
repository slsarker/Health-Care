package Frames;

import Classes.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Menu extends JFrame implements ActionListener, MouseListener{
	JLabel nameLabel, titleLabel, imgLabel;
	JButton npBtn, dpBtn, pInfoBtn,lgtBtn, addocBtn;
	ImageIcon img, icon;
	Font font1, font2;
	JPanel panel;
	Color c1 , c2;
	public Menu(){
		super("HEALTH-CARE");
		this.setSize(900,600);
		icon = new ImageIcon("images/icon.png");
		this.setIconImage(icon.getImage());
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null); 

        c1 = new Color(34,56,255);
		c2 = new Color(102,0,51);
		
		font1 = new Font("Georgia", Font.BOLD, 15);
		font2 = new Font("Cooper Black",Font.BOLD, 35);
		
		panel = new JPanel();
		panel.setLayout(null);
		
		nameLabel = new JLabel("HEALTH-CARE");
		nameLabel.setBounds(340,20,400,100);
		nameLabel.setForeground(c2);
		nameLabel.setFont(font2);
		panel.add(nameLabel);

		titleLabel = new JLabel("Health is Wealth");
		titleLabel.setBounds(372,420,400,200);
		titleLabel.setFont(font1);
		titleLabel.setForeground(Color.BLACK);
		panel.add(titleLabel);
		
		npBtn = new JButton("Add Patient");
		npBtn.setBounds(430,120,190,40);
		npBtn.setFont(font1);
		npBtn.setBackground(Color.CYAN);
		npBtn.setForeground(Color.BLACK);
		npBtn.addMouseListener(this);
		npBtn.addActionListener(this);
		panel.add(npBtn);
		
		dpBtn = new JButton("Discharge Patient");
		dpBtn.setBounds(430,360,190,40);
		dpBtn.setFont(font1);
		dpBtn.setBackground(Color.CYAN);
		dpBtn.setForeground(Color.BLACK);
		dpBtn.addMouseListener(this);
		dpBtn.addActionListener(this);
		panel.add(dpBtn);
		
		pInfoBtn = new JButton("Patient Info");
		pInfoBtn.setBounds(430,280,190,40);
		pInfoBtn.setFont(font1);
		pInfoBtn.setBackground(Color.CYAN);
		pInfoBtn.setForeground(Color.BLACK);
		pInfoBtn.addMouseListener(this);
		pInfoBtn.addActionListener(this);
		panel.add(pInfoBtn);
		
		
		lgtBtn = new JButton("LOGOUT");
		lgtBtn.setBounds(480,450,140,40);
		lgtBtn.setFont(font1);
		lgtBtn.setForeground(Color.WHITE);
		lgtBtn.setBackground(c1);
		lgtBtn.addMouseListener(this);
		lgtBtn.addActionListener(this);
		panel.add(lgtBtn);

		addocBtn = new JButton("Add Doctor");
		addocBtn.setBounds(430,200,190,40);
		addocBtn.setFont(font1);
		addocBtn.setForeground(Color.BLACK);
		addocBtn.setBackground(Color.CYAN);
		addocBtn.addActionListener(this);
		addocBtn.addMouseListener(this);
		panel.add(addocBtn);
		
		img = new ImageIcon("images/pic2.jpg");
		
		imgLabel = new JLabel(img);
		imgLabel.setBounds(0,0,900,600);
		
		panel.add(imgLabel);
		this.add(panel);
	}

	
    public void mouseClicked(MouseEvent me) {}
    public void mousePressed(MouseEvent me) {}
    public void mouseReleased(MouseEvent me) {}

    public void mouseEntered(MouseEvent me) {
        JButton source = (JButton) me.getSource();
        source.setBackground(Color.GREEN);
        source.setForeground(Color.BLACK);
    }

    public void mouseExited(MouseEvent me) {
        JButton source = (JButton) me.getSource();
        source.setBackground(Color.CYAN);
        source.setForeground(Color.BLACK);
    }
	
	public void actionPerformed(ActionEvent ae){
		if (ae.getSource() == npBtn) {
			PList pl = new PList();
			AddPatient ap = new AddPatient(pl);
			ap.setVisible(true);
			this.setVisible(false);
        } else if (ae.getSource() == dpBtn) {
			PtDischarge pd = new PtDischarge();
			pd.setVisible(true);
			this.setVisible(false);
        }else if (ae.getSource() == pInfoBtn) {
			PInfo pi = new PInfo();
			pi.setVisible(true);
			this.setVisible(false);
		}
		else if (ae.getSource() == addocBtn) {
			AddDoctor add = new AddDoctor();
			add.setVisible(true);
			this.setVisible(false);
		}
		else if (ae.getSource() == lgtBtn) {
			int dialog = JOptionPane.YES_NO_OPTION;
			int result = JOptionPane.showConfirmDialog(this, "Are you sure to Logout?", "Logout", dialog);
			if(result == 0){
				JOptionPane.showMessageDialog(this, "Logout Successful!");
				Login li = new Login();
				li.setVisible(true);
				this.setVisible(false);
			} 
			else{
				
			}		
		}
		
	}
		
} 