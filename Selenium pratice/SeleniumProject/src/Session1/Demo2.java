package Session1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo2 {

	public static void main(String[] args) throws InterruptedException {
		 WebDriver dr=new ChromeDriver();
			dr.get("https://practicetestautomation.com/practice-test-login/");
			
           WebElement r = dr.findElement(By.id("username"));
           r.sendKeys("student");
           
           WebElement r1 = dr.findElement(By.id("password"));
           r1.sendKeys("Password123");
           WebElement r2 = dr.findElement(By.id("submit"));
           r2.click();
	}
}
