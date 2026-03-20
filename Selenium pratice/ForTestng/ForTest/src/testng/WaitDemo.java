package testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class WaitDemo {
  @Test
  public void f() {
	  WebDriver d =new ChromeDriver();
	  d.get("https://automationexercise.com/login");
	  d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	  d.findElement(By.name("email")).sendKeys("abcd");
	  
	  
  }
}
