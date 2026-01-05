package GUI;


import Object.*;
import java.awt.*;
import java.awt.event.*;
import java.lang.*;
import javax.swing.*;




public class Detailsframe extends JFrame implements MouseListener,ActionListener
{
	private Patient pp;
	private Frame fr;
	
	JPanel panel2;
	JButton exitBtn1;
	JButton backBtn;
	JLabel namel;
	JTextField ntf;
	JLabel idlabel;
	JTextField idtf;
	JLabel diseaselabel;
	JTextField dtf;
	ImageIcon imgc;
	JLabel imgLabel1;
	
	
	
	public Detailsframe(Patient p)
	{
		
		super ("DETAILS");
		this.pp=p;
		this.setSize(1000,600);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		 panel2=new JPanel();
		panel2.setLayout(null);
		panel2.setBackground(new Color(10,10,10));
		
		 namel =new JLabel("Patient Name");
		namel.setBounds(480,120,270,30);
		namel.setFont(new Font ("TIMES NEW ROMAN",Font.BOLD,18));
		namel.setForeground(Color.BLACK);
		panel2.add(namel);
		
		
			
		
		 ntf = new JTextField();
		ntf.setBounds(480,155,320,30);
		ntf.setBackground(new Color(74,76,78));
		ntf.setForeground(Color.WHITE);
		ntf.setText(pp.getPname());
		panel2.add(ntf);
		
		
		 
		 
		 idlabel =new JLabel("Patient ID");
		idlabel.setBounds(480,200,270,30);
		idlabel.setFont(new Font ("TIMES NEW ROMAN",Font.BOLD,18));
		idlabel.setForeground(Color.BLACK);
		panel2.add(idlabel);
		
		
		 idtf = new JTextField();
		idtf.setBounds(480,235,320,30);
		idtf.setBackground(new Color(74,76,78));
		idtf.setForeground(Color.WHITE);
		idtf.setText(pp.getPid());
		panel2.add(idtf); 
		
		
		 diseaselabel=new JLabel("Disease Name");
		diseaselabel.setBounds(480,280,270,30);
		diseaselabel.setFont(new Font ("TIMES NEW ROMAN",Font.BOLD,18));
		diseaselabel.setForeground(Color.BLACK);
		panel2.add(diseaselabel);
		
		
			
		dtf = new JTextField();
		dtf.setBounds(480,315,320,30);
		dtf.setBackground(new Color(74,76,78));
		dtf.setForeground(Color.WHITE);
		dtf.setText(pp.getDname());
		panel2.add(dtf);
		
		
		
		 exitBtn1= new JButton("EXIT");
		exitBtn1.setBounds(480,380,100,30);
		exitBtn1.setBackground(new Color(174,223,221));
		exitBtn1.addMouseListener(this);
		exitBtn1.addActionListener(this);
		panel2.add(exitBtn1);
		

		backBtn = new JButton("BACK");
		backBtn.setBounds(680,380,100,30);
		backBtn.addMouseListener(this);
		backBtn.addActionListener(this);
		backBtn.setBackground(new Color(174,223,221));
		panel2.add(backBtn);

		
        imgc = new ImageIcon("D:\\PROJECT\\image\\final.jpeg");
		imgLabel1 = new JLabel(imgc);
		imgLabel1.setBounds(0, 0, 1000, 600);
		panel2.add(imgLabel1);
		
		
		this.add(panel2);
		this.setVisible(true);
	}
	
	
	
	
	public void mouseClicked(MouseEvent me){}
	public void mouseReleased(MouseEvent me){}
	public void mousePressed(MouseEvent me){}
	public void mouseEntered(MouseEvent me)
	{
		
		if (me.getSource()==exitBtn1)
			{
			exitBtn1.setBackground(new Color(143,188,218));
			exitBtn1.setForeground(Color.BLACK);
			}
		else if (me.getSource()==backBtn)
		{

			backBtn.setBackground(new Color(143,188,218));
			backBtn.setForeground(Color.BLACK);			

		}
	}
	
	
	
	public void mouseExited(MouseEvent me)
	{
		if (me.getSource()==exitBtn1)
		 {
			exitBtn1.setBackground(new Color(174,223,221));
            exitBtn1.setForeground(Color.BLACK);
		 } 
		 else if (me.getSource()==backBtn)
		{
			backBtn.setBackground(new Color(174,223,221));
            backBtn.setForeground(Color.BLACK);


		}
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		if(ae.getSource()==exitBtn1)
		{
			int choice=JOptionPane.showConfirmDialog(this,"Do you want to exit from the whole system","",JOptionPane.YES_NO_OPTION);
			if (choice==JOptionPane.YES_OPTION)
			{
				System.exit(0);

			}
			else
			{


			}
		
			
		}
		else if (ae.getSource()==backBtn)
		{

				fr=new Frame();
				fr.setVisible(true);
				this.setVisible(false);
		}
		
		
	}

	public static void main(String[] args) {
		Detailsframe f=new Detailsframe(null);
		f.setVisible(true);
	}
	
}