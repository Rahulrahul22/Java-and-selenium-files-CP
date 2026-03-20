import java.util.ArrayList;
import java.util.Collections;

public class Demo {

	
	public static void main(String[] args) {
		ArrayList l = new ArrayList();
		l.add("Z");
		l.add("A");
		l.add("C");
		l.add("B");
		
		System.out.println("Before Sorting:"+1);
		Collections.sort(l);
        System.out.println(l);
		Collections.sort(l,new MyComparator());
		
		System.out.println(l);
		System.out.println("After Sorting:" +1);
		
		
		
 	}
}
