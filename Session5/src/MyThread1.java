
public class MyThread1 implements Runnable {

	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println(Thread.currentThread().getName());
		for (int i = 0; i <=3; i++) {
			try {
				Thread.currentThread().sleep(100);			
				}catch (Exception e) {
				
					e.printStackTrace();
				}
			System.out.println(Thread.currentThread().getName()+" "+i);
			
		}
		System.out.println(Thread.currentThread().getName()+" completed");
		
	}
	
	public static void main(String[] args) {
		MyThread1 r1 =new MyThread1();
		Thread t1 =new Thread(r1);
		MyThread1 r2=new MyThread1();
		Thread t2 =new Thread(r2);
		MyThread1 r3=new MyThread1();
		Thread t3 =new Thread(r3);
		
		
		t1.start();
		t2.start();
		t3.start();
	}

}
