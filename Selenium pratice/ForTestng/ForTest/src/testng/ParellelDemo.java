package testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class ParellelDemo {
	public static WebDriver d;
	  @Test
	  public void chrome() {
		   d= new ChromeDriver();
		  d.get("https://www.google.com");
		  
	  }
	  @Test
	  public void firefox() {
		   d= new FirefoxDriver();
		  d.get("https://www.gmail.com");
	  }
	}