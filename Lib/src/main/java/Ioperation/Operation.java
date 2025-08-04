package Ioperation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import ut.Myconnection;

public class Operation implements IOPerationMethod {
	

	Scanner sc=new Scanner(System.in);
	
		@Override
	public void addBook() throws ClassNotFoundException, SQLException
	{
		Connection con = Myconnection.getConnect();
		
    String sqlUpdate ="insert into book  values(?,?,?,?)";
        
      
		System.out.println("Enter the Book ID");
		int Isbn=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter the author of the book.");
		String author=sc.nextLine();
		System.out.println("Enter the title of the book.");
		String title=sc.nextLine();
		System.out.println("Enter the year of publication.");
		String year=sc.nextLine();
		
		
		  PreparedStatement po = con.prepareStatement(sqlUpdate);
		  po.setInt(1, Isbn);
		  po.setString(2, title);
		  po.setString(3, author);
		  po.setString(4, year);

		  int re = po.executeUpdate();
		  if(re>0) {
			  System.out.println("Book is added");
		  }
		  else {
			  System.out.println("No book found");
		  }
	}
		
		
		
		

		

		@Override
	public  void removeBook() throws ClassNotFoundException, SQLException
	{
		System.out.println("Enter the id for kickout");
		String id=sc.next();
		sc.nextLine();
		
		Connection con = Myconnection.getConnect();
		
	    String sqlUpdate ="DELETE FROM book WHERE id =?";
	    PreparedStatement po = con.prepareStatement(sqlUpdate);
		  po.setString(1, id);
		  
		  int re = po.executeUpdate();
		  if(re>0) {
			  System.out.println("Book is removed\n"+"book id :"+id);
		  }
		  else {
			  System.out.println("nope");
		  }
		

	}
		@Override
	public void display() throws ClassNotFoundException, SQLException {
		
Connection con = Myconnection.getConnect();
		
	    String sqlUpdate ="select * from book";
	    PreparedStatement po = con.prepareStatement(sqlUpdate);
	    ResultSet re = po.executeQuery();
	    while(re.next()) {
        	System.out.println(re.getString(1) +"  "+re.getString(2)+" "+re.getString(3)+" "+re.getString(4));
        }  
		
	}
//	
		@Override
	public void search() throws ClassNotFoundException, SQLException {
Connection con = Myconnection.getConnect();
System.out.println("Enter the id to find");
int id=sc.nextInt();
sc.nextLine();
		
	    String sqlUpdate ="select * from book where id =?";
	    PreparedStatement po = con.prepareStatement(sqlUpdate);
	    po.setInt(1, id);
	    
	    ResultSet re = po.executeQuery();
	    while(re.next()) {
        	System.out.println(re.getString(1) +"  "+re.getString(2)+" "+re.getString(3)+" "+re.getString(4));
        }
        
		
	}
		
		
		@Override
		public void  Update() throws ClassNotFoundException, SQLException {
			
			Connection con = Myconnection.getConnect();
			System.out.println("Enter the id");
			int id=sc.nextInt();
			sc.nextLine();
			String sqlUpdate ="update book set name=?, Aname=? ,year =? where id =?";
	
		 
			
			System.out.println("Enter new  author of the book.");
			String author=sc.nextLine();
			System.out.println("Enter new  title of the book.");
			String title=sc.nextLine();
			System.out.println("Enter new year of publication.");
			String year=sc.nextLine();
			
			
			PreparedStatement po = con.prepareStatement(sqlUpdate);
			  po.setString(1, title);
			  po.setString(2, author);
			  po.setString(3, year);
			  po.setInt(4, id);
			  
			int re = po.executeUpdate();
			 if(re>0) {
				  System.out.println("updated\n"+"book id :"+id);
			  }
			  else {
				  System.out.println("nope");
			  }
			
					
			
		}
		
		
		public void Update1() throws ClassNotFoundException, SQLException {
		    Connection con = Myconnection.getConnect();
		    Scanner sc = new Scanner(System.in);

		    System.out.println("Enter the ID of the book to update:");
		    int id = sc.nextInt();
		    sc.nextLine();

		    System.out.println("Enter the column name to update (e.g., name, Aname, year):");
		    String column = sc.nextLine();

		    System.out.println("Enter the new value for column '" + column + "':");
		    String newValue = sc.nextLine();

		    
		    String sqlUpdate = "UPDATE book SET " + column + " = ? WHERE id = ?";

		    PreparedStatement po = con.prepareStatement(sqlUpdate);
		    po.setString(1, newValue);
		    po.setInt(2, id);

		    int re = po.executeUpdate();

		    if (re > 0) {
		        System.out.println("Book with ID " + id + " updated successfully.");
		    } else {
		        System.out.println("Update failed or book not found.");
		    }

		    po.close();
		    con.close();
		}

	}


