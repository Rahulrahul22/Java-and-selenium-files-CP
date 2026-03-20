
public class Demo1 {
	
public static void main(String[] args) {
	int a,b,c=0;
	try {
		a=Integer.parseInt(args[0]);
		b=Integer.parseInt(args[1]);
		c=a/b;
		System.out.println("c ="+c);
		
	}
	
	catch (Exception e) {
		if(e instanceof ArithmeticException) {
			System.out.println("Denominator should not be zero");
		}else if(e instanceof ArrayIndexOutOfBoundsException) {
				System.out.println("enter atleast two number");
        }
		else if (e instanceof NumberFormatException) {
			System.out.println("enter only integer value");
		}
		else {
			System.out.println("exception occured");
		}
	}
	
	
//	catch (ArrayIndexOutOfBoundsException e) {
//	
//	System.out.println("Atleast two value");
//}catch(NumberFormatException e) {
//			
//	System.out.println("enter only in value");
//	
//	}
//	
//
//	catch(ArithmeticException e) {
//		System.out.println(" value not be zero");
//		
//		
//	}
//	catch (Exception e2) {
//		System.out.println("error");
//		
//	}
//		
////		
//		System.out.println(e);
//	System.out.println(e.getMessage());
////	e.printStackTrace();
//		
//	}
}

}
