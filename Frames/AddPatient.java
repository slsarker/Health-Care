package Frames;
import Classes.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class AddPatient extends JFrame implements MouseListener, ActionListener{
	JLabel  hosLabel, pafLabel,pIdLabel, pnLabel, mbLabel, genLabel, ageLabel, addLabel, appLabel, roomLabel, disLabel, imgLabel;
	JTextField pIdTF, pnTF, mbTF, addTF, refTF, ageTF, disTF, depTF;
	JRadioButton a1, a2, a3;
	JButton addBtn, bckBtn;
	ButtonGroup gBtn;
	JComboBox b1, b2;
	Color c1,c2,c3;
	ImageIcon img, icon;
	Font f1, f2 , f3, f4;
	JPanel panel;
	PList pl;
	
		
	public AddPatient(PList pl){
		super("HEALTH-CARE");
		this.setSize(900,600);
		icon = new ImageIcon("images/icon.png");
		this.setIconImage(icon.getImage());
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);
		this.pl = pl;
		
		c1 = new Color(143,207,225);
		//c2 = new Color(4,196,95);
		c3 = new Color(102,0,51);
		f1 = new Font("Cooper Black",Font.BOLD, 35);
		f2 = new Font("Georgia", Font.BOLD, 18);
		f3 = new Font("Georgia", Font.BOLD, 14);
		f4 = new Font("Segoe Print", Font.PLAIN | Font.BOLD, 16);	
		panel = new JPanel();
		panel.setLayout(null);
		
			
			
			
		hosLabel = new JLabel("HEALTH-CARE");
		hosLabel.setBounds(320,7,400,100);
		hosLabel.setFont(f1);
		hosLabel.setForeground(c3);
		panel.add(hosLabel);
			
			
		pafLabel = new JLabel("Patient Admission Form");
		pafLabel.setBounds(75,65,400,50);
		pafLabel.setFont(f2);
		pafLabel.setForeground(Color.BLACK);
		panel.add(pafLabel);
		
		
		pIdLabel = new JLabel("Patient ID :");
		pIdLabel.setBounds(75,120,90,20);
		pIdLabel.setForeground(Color.BLACK);
		panel.add(pIdLabel);

		pIdTF = new JTextField();
		pIdTF.setBounds(170,120,200,20);
		pIdTF.setFont(f4);
		panel.add(pIdTF);
			 
		pnLabel = new JLabel("Patient Name :");
		pnLabel.setBounds(75,150,90,20);
		pnLabel.setForeground(Color.BLACK);
		panel.add(pnLabel);
			
		pnTF = new JTextField();
		pnTF.setBounds(170,151,200,20);
		pnTF.setFont(f4);
		panel.add(pnTF);
			
		mbLabel = new JLabel("Mobile Number :");
		mbLabel.setBounds(75,190,110,20);
		mbLabel.setForeground(Color.BLACK);
		panel.add(mbLabel);
			
		mbTF = new JTextField();
		mbTF.setBounds(170,190,200,20);
		mbTF.setFont(f4);
		panel.add(mbTF);
			
		genLabel = new JLabel("Gender :");
		genLabel.setBounds(75,220,80,20);
		genLabel.setForeground(Color.BLACK);
		panel.add(genLabel);
			
		a1 = new JRadioButton("Male");
		a1.setBounds(165,222,60,20);
		a1.setBackground(c1);
		panel.add(a1);
			
		a2 = new JRadioButton("Female");
		a2.setBounds(235,222,80,20);
		a2.setBackground(c1);
		panel.add(a2);
			
		a3 = new JRadioButton("Other");
		a3.setBounds(330,222,80,20);
		a3.setBackground(c1);
		panel.add(a3);
			
		gBtn = new ButtonGroup();
		gBtn.add(a1);
		gBtn.add(a2);
		gBtn.add(a3);
			
		ageLabel = new JLabel("Age :");
		ageLabel.setBounds(75,250,90,20);
		ageLabel.setForeground(Color.BLACK);
		panel.add(ageLabel);
			
		ageTF = new JTextField();
		ageTF.setBounds(172,250,93,20);
		ageTF.setFont(f4);
		panel.add(ageTF);
			
		addLabel = new JLabel("Address :");
		addLabel.setBounds(75,280,90,20);
		addLabel.setForeground(Color.BLACK);
		panel.add(addLabel);
			
		addTF = new JTextField();
		addTF.setBounds(172,280,200,20);
		addTF.setFont(f4);
		panel.add(addTF);
				
		appLabel = new JLabel("Appointed Dr. :");
		appLabel.setBounds(75,310,90,20);
		appLabel.setForeground(Color.BLACK);
		panel.add(appLabel);

		RegDoctorList rdl = new RegDoctorList();		
		String DrL[] = rdl.getDoctorNames();	
		 b1 = new JComboBox(DrL);
		 b1.setBounds(175,310,200,20);
		panel.add(b1);
		
		/*String dr[] = {"Choose a Doctor", "Dr.Shamim.", "Dr.Alfaz", "Dr.Kazi" };
		 b1 = new JComboBox(dr);
		 b1.setBounds(175,310,200,20);
		panel.add(b1);*/	
			
		roomLabel = new JLabel("Allocated Room:");
		roomLabel.setBounds(75,340,100,20);
		roomLabel.setForeground(Color.BLACK);
		panel.add(roomLabel);
			
		String rm[] = {" ", "G-301", "G-302", "G-303", "G-304", "G-305","ICU-401", "ICU-402", "CCU-403", "CCU-404", "ICCU-501", "ICCU-502", "HDU-503","HDU-504"};
		 b2 = new JComboBox(rm);
		 b2.setBounds(175,340,90,20);
		panel.add(b2);
			
		disLabel = new JLabel("Diagnosis :");
		disLabel.setBounds(75,390,90,20);
		disLabel.setForeground(Color.BLACK);
		panel.add(disLabel);
			
		disTF = new JTextField();
		disTF.setBounds(172,390,200,20);
		disTF.setFont(f4);
		panel.add(disTF);
	
		addBtn = new JButton("ADD");
		addBtn.setBounds(530,450,90,40);
		addBtn.setFont(f2);
		addBtn.setBackground(Color.BLUE);
		addBtn.setForeground(Color.WHITE);
		addBtn.addMouseListener(this);
		addBtn.addActionListener(this);
		panel.add(addBtn);
			
		bckBtn = new JButton("BACK");
		bckBtn.setBounds(635,450,90,40);
		bckBtn.setFont(f2);
		bckBtn.setBackground(Color.BLUE);
		bckBtn.setForeground(Color.WHITE);
		bckBtn.addMouseListener(this);
		bckBtn.addActionListener(this);
		panel.add(bckBtn);
			
		img = new ImageIcon("images/addd.jpg");
		imgLabel = new JLabel(img);
		imgLabel.setBounds(0,0,900,600);	
		panel.add(imgLabel);
			
			
		
		panel.setBackground(c1);
		this.add(panel);
	} 
		
		
	public void mouseClicked(MouseEvent me){}
	public void mousePressed(MouseEvent me){}
	public void mouseReleased(MouseEvent me){}
	public void mouseEntered(MouseEvent me){
		if(me.getSource () == addBtn){
			addBtn.setBackground(Color.RED);
			addBtn.setForeground(Color.WHITE);
		}
		else if(me.getSource () == bckBtn){
			bckBtn.setBackground(Color.GREEN);
			bckBtn.setForeground(Color.BLACK);
		}
	    
		if(me.getSource () == addBtn){
			addBtn.setBackground(c2);
			addBtn.setForeground(Color.BLACK);
		}
		else if(me.getSource () == bckBtn){
			bckBtn.setBackground(Color.RED);
			bckBtn.setForeground(Color.WHITE);
		}
		 
	}
	 
	public void mouseExited(MouseEvent me){
		if(me.getSource () == addBtn){
			addBtn.setBackground(Color.RED);
			addBtn.setForeground(Color.WHITE);
		}
		else if(me.getSource () == bckBtn){
			bckBtn.setBackground(Color.GREEN);
			bckBtn.setForeground(Color.BLACK);
		}
	    
	 
		if(me.getSource () == addBtn){
			addBtn.setBackground(Color.BLACK);
			addBtn.setForeground(Color.WHITE);
		}
		else if(me.getSource () == bckBtn){
			bckBtn.setBackground(Color.BLACK);
			bckBtn.setForeground(Color.WHITE);
		}
		
		
	}
	
	public void actionPerformed(ActionEvent ae){
		String command = ae.getActionCommand();
		    if (addBtn.getText().equals(command)){
				String pId = pIdTF.getText();
				String PName = pnTF.getText();
				String Mobile = mbTF.getText();
				String age = ageTF.getText();
				String address = addTF.getText(); 
				String Diagnosis = disTF.getText();
				
				String gender = "", room = "", appDoctor = "";
				if(a1.isSelected()){ gender = "Male"; }
				else if(a2.isSelected()){ gender = "Female"; }
				else if(a3.isSelected()){ gender = "Other"; }
				
				
				appDoctor = b1.getSelectedItem().toString();
				room = b2.getSelectedItem().toString();
				if(!pId.isEmpty() && !PName.isEmpty() && !Mobile.isEmpty() && !gender.isEmpty() && !age.isEmpty()  && !address.isEmpty() && !appDoctor.isEmpty() && !room.isEmpty()  && !Diagnosis.isEmpty()){
				
			
					Patient p = new Patient ( pId, PName, Mobile, gender, age, address, appDoctor, room, Diagnosis);
					
					pl.addPatient(p);
					
					
					JOptionPane.showMessageDialog(this, "Patient has added sucessfully");
					Menu menu = new Menu();
					menu.setVisible(true);
					this.setVisible(false);
					
					
				}else {
					JOptionPane.showMessageDialog(this, "You can not leave any filed empty!");
				}
				
				
            }
		
			else if (ae.getSource() == bckBtn){
					Menu pin = new Menu();
					pin.setVisible(true);
					this.setVisible(false);		
			}
	
		
	}
}