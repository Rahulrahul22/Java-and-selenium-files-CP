
public class HelloWorldLambda {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  HelloWorldInterface helloworldinterface =() -> "helllo world";
  System.out.println(helloworldinterface.sayHElloWorld());
	}

}
