package testng;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Screenshot {
  @Test
  public void f() throws IOException, InterruptedException {
	 WebDriver d=new ChromeDriver();

	 d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	 
	 Thread.sleep(3000);
	 WebElement username=d.findElement(By.name("username"));
	 username.sendKeys("rahul");
	 Thread.sleep(3000);
	 File f=username.getScreenshotAs(OutputType.FILE);
	 
	 File desfile= new File("C:\\Users\\raghul.s\\Desktop\\.vs\\Desktop\\Selenium ScreenShot\\img.png");
	  
	 FileUtils.copyFile(f, desfile);
	  
	  
  }
}
