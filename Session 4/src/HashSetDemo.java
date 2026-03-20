import java.util.LinkedHashSet;

public class HashSetDemo {

	public static void main(String[] args) {
		LinkedHashSet<String> h= new LinkedHashSet<String>();
		h.add("a");
		h.add("c");
		h.add("b");
		
		
		System.out.println(h);
		System.out.println(h.add("c"));
		System.out.println(h);
	}
}
