import java.util.Stack;

public class StackDemo {

	public static void main(String[] args) {
		Stack<String> s= new Stack<String>();
		System.out.println(s.empty());
		s.push("a");
		s.push("b");
		s.push("c");
		System.out.println(s);
		System.out.println(s.peek());
		System.out.println(s.pop());
		System.out.println(s);
		System.out.println(s.search("a"));
		System.out.println(s.search("c"));

	
	}
}
