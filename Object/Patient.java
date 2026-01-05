package Object;


import java.io.*;
import java.lang.*;
import java.util.*;


public class Patient 
{
	
	
	private String Pname;
	private String Pid;
	private String Dname;
	
	
	public Patient(){}
	
	
	public Patient (String Pname,String Pid,String Dname)
	{
		
		this.Pname=Pname;
		this.Pid=Pid;
		this.Dname=Dname;
		
	}
	
	public void setPname(String Pname)
	{
		this.Pname=Pname;
		
	}
	public void setPid(String Pid)
	{
		this.Pid=Pid;
		
	}
	public void setDname(String Dname)
	{
		this.Dname=Dname;
		
	}
	
	
	
	public String getPname()
	{
		return Pname;
		
	}
	public String getPid()
	{
		return Pid;
		
	}
	public String getDname()
	{
		return Dname;
		
	}
	
	
	
	
	
	
	public void AddPatient(String Pname,String Pid,String Dname)//ride
	{
		
		try
		{
			File file = new File("./Storage.txt");
			file.createNewFile();
			FileWriter fw = new FileWriter(file,true);
			fw.write(Pname+"\t");
			fw.write(Pid+"\t");
			fw.write(Dname+"\n");
			fw.flush();
			fw.close();
			
			
		}
		
		catch(IOException ioe)
		{
			ioe.printStackTrace();
		}
		
	}
	
	public Boolean getPatient(String Pname,String Pid)
	{
		Boolean check=false;
		File file = new File("./Storage.txt");
		
		
		try
		{
			
			Scanner sc = new Scanner (file);
			while(sc.hasNextLine())
			{
				
				String line = sc.nextLine();
				
				String value[] = line.split("\t");
				
				if(value.length>=2&&value[0].equals(Pname)&& value[1].equals(Pid))//value.length
				{
					check = true ;
					break;
					
				}
				
			}
			
		}
		catch(IOException ioe)
		{
			ioe.printStackTrace();
		}
		
		return check;
		
	}
	public boolean checkid(String pid,Patient a)
	{
		
		Boolean flag=false;
		File file =new File("./Storage.txt");
	
		try{
			
		Scanner sc=new Scanner(file);
		
	
		while(sc.hasNextLine())
		{
			String line = sc.nextLine();
			String value[]=line.split("\t");
			if(value.length>2&&value[1].equals(pid))
			{
				a.setDname(value[2]);
				a.setPname(value[0]);
				flag= true;
				break;
				
			}
			
		}
		
		}
		catch(IOException ioe)
		{
			ioe.printStackTrace();
		}
		return flag;
		
	}


	
	
	
	
}
