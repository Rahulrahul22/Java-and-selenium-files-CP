package Session1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radiobutton {
public static void main(String[] args) throws InterruptedException {
	 WebDriver dr=new ChromeDriver();
		dr.get("https://demo.automationtesting.in/Register.html");
		 WebElement r = dr.findElement(By.name("radiooptions"));
		 WebElement r1 = dr.findElement(By.id("checkbox1"));
		 WebElement r2 = dr.findElement(By.id("checkbox2"));
		 WebElement r3 = dr.findElement(By.id("checkbox3"));
	
		 
		 Thread.sleep(3000);
		 r.click();
		 r1.click();
		 r2.click();
		 r3.click();
}
}
