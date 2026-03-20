import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class HashMapDemo {
	public static void main(String[] args) {
		
	
	HashMap<String , Integer> h=new HashMap<String,Integer>();
	h.put("rahul",100);
	h.put("priyanka",500);
	h.put("nikitha",200);
System.out.println(h);


Collection<Integer> c=h.values();
	System.out.println(c);
	
	Set s1=h.entrySet();
	System.out.println(s1);
	Iterator itr=s1.iterator();
	
	while(itr.hasNext()) {
		Map.Entry<String, Integer> m=(Map.Entry<String, Integer>) itr.next();
		System.out.println(m.getKey()+" "+m.getValue());
		if(m.getKey().equals("nikitha")) {
		  m.setValue(2000);
	}
	}
	System.out.println(h);
	}	
}
