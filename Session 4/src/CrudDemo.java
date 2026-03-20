import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;

public class CrudDemo {
	
	
	public static void main(String[] args) {
		
		LinkedList<String> list =new LinkedList<String>();
		Scanner s = new Scanner(System.in);
		
		int choice;
		
		
		do {
			System.out.println("CRUD DEMO");
			System.out.println("1. Add Element(create) ");
			System.out.println("2. View Element (Read)");
			System.out.println("3.Update");
			System.out.println("4.Delete ");
			System.out.println("5.Exit ");
			System.out.println("Enter your Choice: ");
			choice =s.nextInt();
 
			switch(choice) {
			case 1:
				System.out.println("Enter Element to Add: ");
            String element =s.next();
            list.add(element);
            System.out.println("added successfully");
            break;
            
			case 2:
				System.out.println("List elements are as follows: ");
				
				for (int i = 0; i < list.size(); i++) {
				System.out.println(i+" "+list.get(i));
		
				}
				
				break;
				
		    case 3:
			System.out.println("Enter index to update: ");
			int index = s.nextInt();
			if(index >=0 && index<list.size()) {
				System.out.println("Enter new value");
				String newValue =s.next();
				list.set(index,newValue);
				System.out.println("Element updated");
				
			}else {
				System.out.println("Invalid Index");
	
				}
			break;
			
		    case 4:
		    	System.out.println("Enter index to delete :");
		    	int index1=s.nextInt();
		    	if(index1 >=0 && index1<list.size()) {
		    		
		    		list.remove(index1);
		    	}
		    	else {
		    		System.out.println("Invalid Index");
		    	}
		    	break;
		    	
		    case 5:
		    	System.out.println("Exiting");
		    	System.exit(0);
		    
		    	
		   break;
			
			default:
				System.out.println("you entered wrong choice");
				
			}
			
		}while(choice !=5);
		s.close();
	}

}
