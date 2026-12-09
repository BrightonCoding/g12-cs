package Namelist;


// The "UseNameList" class.
// This is a main method to test the class NameList.
import java.io.*;
import java.util.*;

public class UseNameList
{
    public static void main (String [] args)
    {
	Scanner input = new Scanner(System.in);
	char command;
	// Instantiate an object of NameList class.
    // NameList obj = new NameList();
	SortedList obj = new SortedList();
	
	
	System.out.println ("Commands you can give after the prompt");
	System.out.println ("i to insert a name");
	System.out.println ("d to delete a name");
	System.out.println ("p to print the list");
	System.out.println ("q to quit");
	while (true)
	{
	    
	    System.out.print (">"); // Prompt for command.
	    command = input.next().charAt(0);
	    // Fill in the actions for each menu option below.
	    

        if (command == 'i'){
            String name = input.next();
	    	obj.insert(name);
	    }

        if (command == 'd'){
            String name = input.next();
	    	obj.delete(name);
	    }

        if (command == 'p'){
	    	obj.printList();
	    }

        if (command == 'q'){
	    	break;
	    }
	}
    } // main method
} // UseNameList class