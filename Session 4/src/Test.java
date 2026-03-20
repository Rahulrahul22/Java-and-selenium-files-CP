import java.util.TreeSet;

public class Test {

	
	
	public static void main(String[] args) {
//		System.out.println("a".compareTo("a"));
		
		
		TreeSet<Integer> t=new TreeSet <Integer>(new MyComperator());
		
		
		t.add(10);
		t.add(0);
		t.add(10);
		
		t.add(15);
		
		System.out.println(t);
		
	}
}
