import java.util.Vector;

public class VectorDemo {
  
	public static void main(String[] args) {
		Vector<Integer> v= new Vector<Integer>();
		System.out.println(v.capacity());
		
		
		for (int i = 0; i <=30; i++) {
			v.addElement(i);
			
			
		}
		System.out.println(v);

		v.addElement(10);
		System.out.println(v.capacity());
		System.out.println(v);
	
	

	}
}
