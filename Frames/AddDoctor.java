package Frames;
import Classes.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class AddDoctor extends JFrame implements ActionListener {
    JLabel idLabel, userLabel, programLabel, imgLabel,userLabel2,dnmLabel;
    JTextField userTF,dIdTF;
    JButton add, backBtn;
    JComboBox dept;
    Color color1 , c2;
    Font font1, font2, f3;
    ImageIcon img,icon;
    JPanel panel;
    RegDoctorList rdl;

    public AddDoctor() {
        super("HEALTH-CARE");
        this.setSize(900, 600);
        icon = new ImageIcon("images/icon.png");
        this.setIconImage(icon.getImage());
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.rdl = new RegDoctorList(); 

        color1 = new Color(143, 207, 225);
        c2 = new Color(102,0,51);

        font1 = new Font("Cooper Black",Font.BOLD, 35);
        font2 = new Font("Biome", Font.BOLD, 18);
        f3 = new Font("Segoe Print", Font.PLAIN | Font.BOLD, 16);
    
        panel = new JPanel();
        panel.setLayout(null);

        userLabel = new JLabel("HEALTH-CARE");
        userLabel.setBounds(320, 10, 400, 100);
        userLabel.setFont(font1);
        userLabel.setForeground(c2);
        panel.add(userLabel);

        userLabel2 = new JLabel("Doctor Registration");
        userLabel2.setBounds(370, 120, 450, 30);
        userLabel2.setForeground(Color.BLACK);
        userLabel2.setFont(font2);
        panel.add(userLabel2);

        idLabel = new JLabel("Doctor ID: ");
        idLabel.setBounds(250, 200, 200, 30);
        idLabel.setFont(font2);
        idLabel.setForeground(Color.BLACK);
        panel.add(idLabel);

        dIdTF = new JTextField();
        dIdTF.setBounds(370, 200, 200, 30);
        dIdTF.setFont(f3);
        panel.add(dIdTF);

        dnmLabel = new JLabel("Doctor Name: ");
        dnmLabel.setBounds(250, 250, 200, 30);
        dnmLabel.setFont(font2);
        dnmLabel.setForeground(Color.BLACK);   
        panel.add(dnmLabel);

        userTF = new JTextField();
        userTF.setBounds(370, 250, 200, 30);
        userTF.setFont(f3);
        panel.add(userTF);

        programLabel = new JLabel("Department:");
        programLabel.setBounds(250, 300, 200, 30);
        programLabel.setFont(font2);
        programLabel.setForeground(Color.BLACK);    
        panel.add(programLabel);

        String items[] = {"MEDICINE", "CARDIOLOGY", "NEUROSURGERY", "ONCOLOGIST", "ORTHOPEDICS", "SURGERY", "PSYCHIATRY", "ANESTHESIOLOGY"};
        dept = new JComboBox(items);
        dept.setBounds(370, 300, 200, 30);
        panel.add(dept);

        add = new JButton("Register");
        add.setBounds(500, 470, 100, 40);
        add.setBackground(Color.BLUE);
        add.setForeground(Color.WHITE);
        add.setOpaque(true);
        add.addActionListener(this);
        panel.add(add);

        backBtn = new JButton("BACK");
        backBtn.setBounds(620, 470, 100, 40);
        backBtn.setBackground(Color.RED);
        backBtn.setForeground(Color.WHITE);
        backBtn.setOpaque(true);
        backBtn.addActionListener(this);
        panel.add(backBtn);

        img = new ImageIcon("images/pic1.jpg");
        imgLabel = new JLabel(img);
        imgLabel.setBounds(0,0,900,600);
        panel.add(imgLabel);

        panel.setBackground(color1);
        this.add(panel);
    }

    public void actionPerformed(ActionEvent ae) {
        String command = ae.getActionCommand();
        if (ae.getSource() == backBtn) {
            Menu main = new Menu();
            main.setVisible(true);
            this.setVisible(false);
        } else if (ae.getSource() == add) {
            String id = dIdTF.getText();
            String name = userTF.getText();
            String department = dept.getSelectedItem().toString();

            if (!id.isEmpty() && !name.isEmpty() && !department.isEmpty()) {
                Doctor d = new Doctor(id, name, department);
                rdl.addDoctor(d);
                JOptionPane.showMessageDialog(this, "Doctor Added!");
                this.setVisible(false);
				Menu main = new Menu();
                main.setVisible(true);
			
            } else {
                JOptionPane.showMessageDialog(this, "You can not leave any field empty!");
            }
        }
    }
}