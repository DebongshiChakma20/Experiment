package GUI;


import Object.*;
import java.awt.*;
import java.awt.event.*;
import java.lang.*;
import javax.swing.*;



public class Frame extends JFrame implements MouseListener,ActionListener
{
	JPanel panel;
	JLabel lb1;
	JLabel imgLabel;
	ImageIcon img;
	JTextField tf;
	JLabel lb2;
	JLabel lb3;
	JTextField tf2;
	JTextField tf3;
	JLabel lb4;
	JLabel lb5;
	JButton addBtn;
	JButton searchBtn;
	JButton exitBtn;
	JButton showBtn;
	Detailsframe df;
	JRadioButton rb1,rb2;
	ButtonGroup bg;
	JComboBox cb;
	public Frame()
	{
		super("Patient add and check list ");
		this.setSize(1000,600);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		JPanel panel=new JPanel();
		panel.setLayout(null);
		panel.setBackground(new Color(10,10,10));
		
		
		
		 lb1=new JLabel("Enter the name of the patient");
		lb1.setBounds(410,120,270,30);
		lb1.setFont(new Font ("TIMES NEW ROMAN",Font.BOLD,18));
		lb1.setForeground(Color.BLACK);
		panel.add(lb1);
		
		
		
		 tf = new JTextField();
		tf.setBounds(410,155,320,30);
		tf.setBackground(new Color(74,76,78));
		tf.setForeground(Color.WHITE);
		panel.add(tf);
		
		
		 lb2=new JLabel("Enter patient ID");
		lb2.setBounds(410,200,270,30);
		lb2.setFont(new Font ("TIMES NEW ROMAN",Font.BOLD,18));
		lb2.setForeground(Color.BLACK);
		panel.add(lb2);
		
		 
		
		 tf2 = new JTextField();
		tf2.setBounds(410,235,320,30);
		tf2.setBackground(new Color(74,76,78));
		tf2.setForeground(Color.WHITE);
		panel.add(tf2); 


        lb3=new JLabel("Enter disease name");
		lb3.setBounds(410,280,270,30);
		lb3.setFont(new Font ("TIMES NEW ROMAN",Font.BOLD,18));
		lb3.setForeground(Color.BLACK);
		panel.add(lb3);

		
		tf3 = new JTextField();
		tf3.setBounds(410,315,320,30);
		tf3.setBackground(new Color(74,76,78));
		tf3.setForeground(Color.WHITE);
		panel.add(tf3);
		
		 lb5=new JLabel("WELCOME!!");
		lb5.setBounds(100,125,270,30);
		lb5.setFont(new Font ("TIMES NEW ROMAN",Font.BOLD,18));
		lb5.setForeground(Color.BLACK);
		panel.add(lb5);
		
		
		 lb4=new JLabel("DOCTOR");
		lb4.setBounds(110,140,270,30);
		lb4.setFont(new Font ("TIMES NEW ROMAN",Font.BOLD,18));
		lb4.setForeground(Color.BLACK);
		panel.add(lb4);
		
		
		
		 addBtn= new JButton("ADD");
		addBtn.setBounds(410,365,100,30);
		addBtn.setBackground(new Color(174,223,221));
		addBtn.setForeground(Color.BLACK);
		addBtn.addMouseListener(this);
		addBtn.addActionListener(this);
		panel.add(addBtn);
		
		 exitBtn= new JButton("EXIT");
		exitBtn.setBounds(510,365,100,30);
		exitBtn.setBackground(new Color(174,223,221));
		exitBtn.setForeground(Color.BLACK);
		exitBtn.addMouseListener(this);
		exitBtn.addActionListener(this);
		panel.add(exitBtn);
		
		
			
		 searchBtn= new JButton("SEARCH");
		searchBtn.setBounds(610,365,100,30);
		searchBtn.addMouseListener(this);
		searchBtn.addActionListener(this);
		searchBtn.setBackground(new Color(174,223,221));
		searchBtn.setForeground(Color.BLACK);
		panel.add(searchBtn); 
		
		
		showBtn= new JButton("Show");
		showBtn.setBounds(510,400,100,30);
		showBtn.addMouseListener(this);
		showBtn.addActionListener(this);
		showBtn.setBackground(new Color(174,223,221));
		showBtn.setForeground(Color.BLACK);
		panel.add(showBtn);
		
		rb1=new JRadioButton("New Patient");
		rb1.setBounds(775,180,100,30);
		rb1.setOpaque(false);
		rb1.setFocusPainted(false);
		rb1.setForeground(Color.BLACK);
		panel.add(rb1);
		

		rb2=new JRadioButton("Old Patient");
		rb2.setBounds(775,210,100,30);
		rb2.setOpaque(false);//transparent kore with the background
		rb2.setFocusPainted(false);//boarderline dur kore
		rb2.setForeground(Color.BLACK);
		panel.add(rb2);
		
		
		bg=new ButtonGroup();
		bg.add(rb1);
		bg.add(rb2);


		
		String stype[]={"First Stage","Second Stage","Critical Stage"};
		cb=new JComboBox(stype);
		cb.setBounds(775,250,170,35);
		cb.setOpaque(false);
		cb.setBackground((new Color(174,223,221)));
		cb.setForeground(Color.BLACK);
		panel.add(cb);



        img = new ImageIcon("D:\\PROJECT\\image\\final.jpeg");
		imgLabel = new JLabel(img);
		imgLabel.setBounds(0, 0, 1000, 600);
		panel.add(imgLabel);

        
        
		
		this.add(panel);
		
		
	}
	
	
	public void mouseClicked(MouseEvent me){}
	public void mouseReleased(MouseEvent me){}
	public void mousePressed(MouseEvent me){}
	public void mouseEntered(MouseEvent me)
	{
		if(me.getSource()==addBtn)
		{
			addBtn.setBackground(new Color(143,188,218));
			addBtn.setForeground(Color.BLACK);
			
		}
		else if(me.getSource()==searchBtn)
		{
			searchBtn.setBackground(new Color(143,188,218));
			searchBtn.setForeground(Color.BLACK);
			
		}
		
		else if (me.getSource()==exitBtn)
		{
			exitBtn.setBackground(new Color(143,188,218));
			exitBtn.setForeground(Color.BLACK);
			
			
		}
		
		else if (me.getSource()==showBtn)
		{
			showBtn.setBackground(new Color(143,188,218));
			showBtn.setForeground(Color.BLACK);
			
			
		}
		
		
	}
	public void mouseExited(MouseEvent me)
	{
		
		if(me.getSource()==addBtn)
		{
			addBtn.setBackground(new Color(174,223,221));
			addBtn.setForeground(Color.BLACK);
			
		}
		else if(me.getSource()==searchBtn)
		{
			searchBtn.setBackground(new Color(174,223,221));
			searchBtn.setForeground(Color.BLACK);
			
		}	
		else if (me.getSource()==exitBtn)
		{
			exitBtn.setBackground(new Color(174,223,221));
			exitBtn.setForeground(Color.BLACK);
			
			
		}
		else if (me.getSource()==showBtn)
		{
			showBtn.setBackground((new Color(174,223,221)));
			showBtn.setForeground(Color.BLACK);;
			
			
		}
		
	}
	
	
        
	public void actionPerformed(ActionEvent ae){
		
		String name=tf.getText();
		String id= tf2.getText();
		String disname= tf3.getText();
		String command=ae.getActionCommand();
		
		
		if(ae.getSource()==addBtn)
		{
			if(!tf.getText().isEmpty()&&!tf2.getText().isEmpty() && !tf3.getText().isEmpty())
			{
				
				
					Patient p=new Patient(name,id,disname);
					p.AddPatient(name,id,disname);
					tf.setText("");
					tf2.setText("");
					tf3.setText("");
					JOptionPane.showMessageDialog(this,"ADDED!!!");
				
				
		
			}
			else{
				
				JOptionPane.showMessageDialog(this,"ENTER NAME,ID & DISEASE TO ADD");
				
			}
			
			
			
			
		}
		
		else if (ae.getSource()==searchBtn)
		{
			if(!tf.getText().isEmpty()&&!tf2.getText().isEmpty())
			{
			Patient p = new Patient();
			p.setPname(name);
			p.setPid(id);
			tf.setText("");
			tf2.setText("");
			tf3.setText("");
			
			
			if(p.getPatient(name,id)==true)
			{
				JOptionPane.showMessageDialog(this,"Found");
				
			}
			else
			{
				JOptionPane.showMessageDialog(this,"Not Found");
			}
			
			
			}
			else{
				
				JOptionPane.showMessageDialog(this,"ENTER ID AND NAME");
			}
		
			
			
		}
		else if (ae.getSource()==exitBtn)
		{
			
			int choice= JOptionPane.showConfirmDialog(this,"Do you want to exit?","",JOptionPane.YES_NO_OPTION);
			if(choice==JOptionPane.YES_OPTION)
			{
				JOptionPane.showMessageDialog(this,"Good bye!");
				System.exit(0);
			}
			else
			{
				JOptionPane.showMessageDialog(this,"you stayed!");
				
			}
			
		}
		
		
		else if (ae.getSource()==showBtn)
		{
			
			Patient p= new Patient ();
				p.setPid(id);
			if(!tf2.getText().isEmpty())
			{
				if (p.checkid(id,p)==true)
			
			{
				df=new Detailsframe(p);
				df.setVisible(true);
				this.setVisible(false);
				
			}
			else
			{
				JOptionPane.showMessageDialog(this,"enter valid id");
				
			}
			
		}
		
	
		}
	

	}

	public static void main(String[] args) {
		Frame f=new Frame();
		f.setVisible(true);
	}
}