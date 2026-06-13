package Frames;
import Classes.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.*;

public class PInfo extends JFrame implements ActionListener {

    JLabel userLabel, imgLabel;
    JButton back;
    Color c1, c2;
    Font font1, font2;
    ImageIcon img, icon;
    JPanel panel;
    JTable table;
    DefaultTableModel model;

    public PInfo() {
        super("HEALTH-CARE");
        this.setSize(900, 600);
        icon = new ImageIcon("images/icon.png");
		this.setIconImage(icon.getImage());
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        c1 = new Color(102,255,102);
		c2 = new Color(102,0,51);
		
		font1 = new Font("Georgia", Font.BOLD, 20);
		font2 = new Font("Cooper Black",Font.BOLD, 35);

        panel = new JPanel();
        panel.setLayout(null);

        userLabel = new JLabel("HEALTH-CARE");
        userLabel.setBounds(320, 20, 400, 100);
        userLabel.setFont(font2);
        userLabel.setForeground(c2);
        panel.add(userLabel);

        userLabel = new JLabel("Patient List ");
        userLabel.setBounds(360, 90, 400, 50);
        userLabel.setFont(font1);
        userLabel.setForeground(Color.BLACK);
        panel.add(userLabel);

		model = new DefaultTableModel();
        table = new JTable(model);
		table.setBackground(c1);
		table.setFont(new Font("Times New Roman", Font.BOLD, 16));
		
		model.addColumn("Patient ID");
        model.addColumn("Name");
        model.addColumn("Gender");
		model.addColumn("Appointed Dr.");
		model.addColumn("Room No.");
		model.addColumn("diagnosis");

        PList pli = new PList();
        for(int i = 0; i < pli.patientList.length; i++) {
			Patient pl = pli.patientList[i];
            if (pl != null) {
                model.addRow(new Object[]{pl.getId(), pl.getName(), pl.getGender(), pl.getAppointedDoctor(), pl.getRoom(), pl.getDiagnosis()});
            }
        }
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(70, 150, 750, 270);
        panel.add(scrollPane);

        back = new JButton("BACK");
        back.setBounds(620, 470, 100, 40);
        back.setBackground(Color.RED);
        back.setForeground(Color.WHITE);
        back.setOpaque(true);
        back.addActionListener(this);
        panel.add(back);

        img= new ImageIcon("images/pifo1.jpg");
		
		imgLabel = new JLabel(img);
		imgLabel.setBounds(0,0,900,600);
		panel.add(imgLabel);

        panel.setBackground(Color.WHITE);
        this.add(panel);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == back) {
            Menu me = new Menu();
            me.setVisible(true);
            this.setVisible(false);
        }
    }
}