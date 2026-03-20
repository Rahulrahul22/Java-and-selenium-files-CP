import java.util.Arrays;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args) {
		
		
		String s[]= {"a","c","b"};
		List l=Arrays.asList(s);
		System.out.println(l);
		s[0]="K";
		
		System.out.println(l);
		l.set(1, "c");
		System.out.println(l);
		
		
		
		
	}
	
}
