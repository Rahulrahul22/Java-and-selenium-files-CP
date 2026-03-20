
public class D extends C {
	
	
	public D m1() {
		return new D();
		
	}

	
	public void getMsg() {
		System.out.println("hello");
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
   new D().m1().getMsg();
	}

}
