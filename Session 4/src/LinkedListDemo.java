import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListDemo {

	public static void main(String[] args) {
      LinkedList<Comparable> l =new LinkedList();
       
       
       l.add("rahul");
       l.add(30);
       l.add("nikitha");
       l.add(30);

       
       Iterator<Integer> itr =l.iterator();
       
        while(itr.hasNext()) {
        	int i = itr.next();
        	if ((i%2)==0) {
        		System.out.println(i);
        	}else {
        		itr.remove();
        	}
        	
        	
        	System.out.println("---------");
        	System.out.println(l);
        }
       
       
       
       
       
       
       
       
       
       
       
       
//       for (Object i:l) {
//    	   System.out.println(i);
//    	   
//       }
//       
//       System.out.println(l);
//       l.addFirst("nikitha");
//       l.addLast("rahul");
//       l.removeFirst();
//       l.removeLast();
//       System.out.println(l);
	}

}
