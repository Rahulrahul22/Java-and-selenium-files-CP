package Session1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NegativeTesting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 WebDriver dr=new ChromeDriver();
			dr.get("https://practicetestautomation.com/practice-test-login/");
			
          WebElement r = dr.findElement(By.id("username"));
          r.sendKeys("student");
          String str =r.getAttribute("name");
          String str1 =r.getTagName();

          
          System.out.println(str);
          System.out.println(str1);
          System.out.println(r.getSize());
          System.out.println(r.isDisplayed());
          System.out.println(r.isEnabled());
          System.out.println(r.isSelected());
          
          
          
          
          WebElement r1 = dr.findElement(By.id("password"));
          r1.sendKeys("Password123");
//          r1.clear();
          WebElement r2 = dr.findElement(By.id("submit"));
          r2.click();
          
//          WebElement errormsg = dr.findElement(By.id("error"));
//          String s=errormsg.getText();
//          System.out.println(s);
	}

}
