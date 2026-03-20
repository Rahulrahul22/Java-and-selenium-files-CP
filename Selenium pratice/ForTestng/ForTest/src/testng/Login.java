package testng;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;

public class Login {
	  WebDriver d;
  @Test
  @Parameters({"username","password"})
  public void f(String username,String password) throws InterruptedException {
	  Thread.sleep(3000);
		d.findElement(By.name("username")).sendKeys(username);
		d.findElement(By.name("password")).sendKeys(password);
//		d.findElement(By.id("submit-login")).click();
	
  }
  @BeforeTest
  public void beforeTest() {
	  d=new ChromeDriver();
	  d.get("https://practice.expandtesting.com/login");
  }

  @AfterTest
  public void afterTest() throws InterruptedException {
	  Thread.sleep(30000);
	  d.quit();
  }

}
