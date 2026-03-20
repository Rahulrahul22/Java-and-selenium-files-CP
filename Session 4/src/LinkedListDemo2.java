import java.util.LinkedList;
import java.util.ListIterator;

public class LinkedListDemo2 {
public static void main(String[] args) {
	LinkedList<String> l = new LinkedList<String>();
	l.add("Rojar");
	l.add("nixon");	
	l.add("rahul");
	l.add("saran");


ListIterator<String> itr =l.listIterator();
while(itr.hasPrevious()) {
	String s=itr.previous();
//	if(s.equals("rahul")) {
//	itr.remove();
//    itr.set("kaushik");
//	}
}


System.out.println(l);
}




}
