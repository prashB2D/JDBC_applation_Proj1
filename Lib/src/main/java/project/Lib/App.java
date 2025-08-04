package project.Lib;

import java.util.Scanner;
import ut.*;

import Ioperation.*;
public class App 
{
    public static void main( String[] args ) throws Exception
    {
        System.out.println( "Select the operation" );
        
        Operation lib=new Operation();
		Scanner sc=new Scanner(System.in);
		while(true)
		{
		    System.out.println("\n 1.Add to  DB");
		    System.out.println("\n 2.Remove from DB");
		    System.out.println("\n 3.Search ");
		    System.out.println("\n 4.Display DB");
		    System.out.println("\n 5.Update DB");
		    System.out.println("\n 5. single Update DB");
		    System.out.println("\n 6.Exit");
		    int ch=sc.nextInt();
		    switch(ch) {
		    case 1:{
		    	lib.addBook();
		    	break;
		   
		    }
		    case 2:{
		
		    	lib.removeBook();
		    	break;
		    }
		    case 3:{
		    	
		    	lib.search();
		    	break;
		    }
		    case 4:{
		    	lib.display();
		    	break;
		    	
		    }
		    case 5:{
		    	lib.Update();
		    	break;
		    }
		    case 6:{
		    	lib.Update1();
		    	break;
		    }
		    case 7:{
		    	System.exit(0);
		    	break;
		    }
		    default:{
		    	throw new IllegalArgumentException("Unexpected choice");
		    
		    
		    }
					
	}
        
        
        

    }
}
}
