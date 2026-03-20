import java.io.Serializable;
import java.util.ArrayList;
import java.util.RandomAccess;

public class ArrayListDemo {

	public static void main(String[] args) {
		
//		ArrayList l=new ArrayList();
		ArrayList<Integer> l=new ArrayList<Integer>();
		
		l.add(10);
//		l.add("a");
		l.add(10);
		l.add(null);
		
	System.out.println(l);	
	
	l.remove(1);
	System.out.println(l);
	
	l.add(0, 3);
	
	System.out.println(l);
	
 
	
	System.out.println(l instanceof Serializable );
	
	System.out.println(l instanceof Cloneable );
	System.out.println(l instanceof RandomAccess);
	}
	
	
	
}
