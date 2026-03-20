package Session1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Task3 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 WebDriver dr=new ChromeDriver();
			dr.get("https://demo.automationtesting.in/Register.html");
			dr.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("Rahul");
			dr.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("Rahul");
			dr.findElement(By.xpath("//textarea[@rows='3']")).sendKeys("26/8, 12th lane changepoond technology");
			dr.findElement(By.xpath("//input[@type='email']")).sendKeys("rah@email.com");
			dr.findElement(By.xpath("//input[@type='tel']")).sendKeys("9876578976");
			
			
			 WebElement r = dr.findElement(By.name("radiooptions"));
			 WebElement r1 = dr.findElement(By.id("checkbox1"));
			 WebElement r2 = dr.findElement(By.id("checkbox2"));
			 WebElement r3 = dr.findElement(By.id("checkbox3"));
		
			 
			 Thread.sleep(3000);
			 r.click();
			 r1.click();
			 r2.click();
			 r3.click();
			 
			 WebElement l = dr.findElement(By.id("msdd")); 
			 l.click();
			 
			 
			 
			Thread.sleep(3000);
			WebElement drop=dr.findElement(By.id("yearbox")); 
				Select s=new Select(drop);
				s.selectByVisibleText("2002");
				WebElement drop1=dr.findElement(By.xpath("//select[@placeholder='Month']")); 
				Select s1=new Select(drop1);
				s1.selectByVisibleText("May");
				WebElement drop2=dr.findElement(By.xpath("//select[@placeholder='Day']")); 
				Select s2=new Select(drop2);
				s2.selectByVisibleText("22");
				
	}

}
