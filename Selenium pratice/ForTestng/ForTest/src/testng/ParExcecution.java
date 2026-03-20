package testng;

import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;

public class ParExcecution {
  @Test(dataProvider = "dp")

  public void f(String n, String s) throws InterruptedException {
	  WebDriver d=  new ChromeDriver();
	  d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  Thread.sleep(3000);
	  d.findElement(By.name("username")).sendKeys(n);
	  d.findElement(By.name("password")).sendKeys(s);
  }

  @DataProvider
  public Object[][] dp() {
    return new Object[][] {
    	  new Object[] { "abcd", "12455" },
          new Object[] { "manager", "80485608" },
    };
  }
}
