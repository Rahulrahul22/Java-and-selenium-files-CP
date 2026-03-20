
public class YeildDemo implements Runnable {

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for (int i = 0; i <=4; i++) {
		
			if (i==2) {
				Thread.yield();
			}else {
				System.out.println(i+" "+Thread.currentThread().getName());
				
			}
		}
	}
	public static void main(String[] args) {
	      Thread t1 =new Thread(new YeildDemo()
	    		  );
	        Thread t2 =new Thread(new YeildDemo());
	        Thread t3 =new Thread(new YeildDemo());
			
	        
	        t1.start();
	        t2.start();
	        t3.start();
	}
	

}
