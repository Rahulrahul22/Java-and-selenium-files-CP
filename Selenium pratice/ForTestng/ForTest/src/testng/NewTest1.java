package testng;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;

public class NewTest1 {
	  WebDriver d;
  @Test
  public void f() throws InterruptedException {
	  Thread.sleep(3000);
	d.findElement(By.name("q")).sendKeys("welcome");
  }
  @BeforeTest
  public void beforeTest() {
	d=new ChromeDriver();
	  d.get("https://www.google.com/");
  }

  @AfterTest
  public void afterTest() {
	  d.quit();
  }

}
