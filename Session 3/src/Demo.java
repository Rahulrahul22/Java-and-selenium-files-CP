
public class Demo {
	
	
	public static void getMessage() {
		msg();
		
	}

	private static void msg() {
		try {
			int no=10/0;
			System.out.println("no = "+no);
		}catch (Exception e) {
			
		System.out.println("exception handeled");
	}
		System.out.println("demo");
		
	}
	
	public static void main(String[] args) {
		Demo.getMessage();
		System.out.println("finish");
	}

}
