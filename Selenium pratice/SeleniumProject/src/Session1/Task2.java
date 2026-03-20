package Session1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 WebDriver dr=new ChromeDriver();
			dr.get("https://ess.changepond.com/");
			
			dr.manage().window().maximize();
			Thread.sleep(3000);
			
			dr.findElement(By.id("empid")).sendKeys("4858");
			Thread.sleep(3000);
			dr.findElement(By.xpath("//*[@id=\"outlined-adornment-password\"]")).sendKeys("Shankar@1722");
			Thread.sleep(3000);
		    dr.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/main/div[2]/div/div/form/button")).click();
		    Thread.sleep(3000);
		
		     dr.quit();  
		
	}

}
