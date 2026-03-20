import java.util.PriorityQueue;

public class QueueDemo {

	public static void main(String[] args) {
	  PriorityQueue<Integer> p=new PriorityQueue<Integer>();
	  System.out.println(p.peek());
	  
	  for (int i = 0; i <=10; i++) {
		  p.offer(i);
		  
		
	}
	  System.out.println(p);
	  System.out.println(p.poll());
	  System.out.println(p);
	  
	  
	}
}
