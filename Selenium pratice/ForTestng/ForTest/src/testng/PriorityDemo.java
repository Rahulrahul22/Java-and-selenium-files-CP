package testng;

import org.testng.SkipException;
import org.testng.annotations.Test;

public class PriorityDemo {
	  @Test(priority=1)
	  public void Reg() {
		  System.out.println("Reg test case");
	  }
	  @Test(priority='b')
	  public void Login() {
		  System.out.println("Login Test  Case");
	  }
	  @Test(priority='a')
	  public void Home() {
		  System.out.println("Home Tet Case");
	  }
	  @Test(priority=3)
	  public void Logout() {
		  throw new SkipException("under construction");
// 	  System.out.println("Log-out test cases");
	  }
}

