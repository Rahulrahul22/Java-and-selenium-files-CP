package Session1;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task1 {
	public static void main(String[] args) throws InterruptedException {
	    WebDriver dr=new ChromeDriver();
		dr.get("https://ess.changepond.com/");
		
		dr.manage().window().maximize();
		
		System.out.println(dr.manage().window().getSize());
		
	    System.out.println(dr.getTitle());
		
		dr.manage().window().minimize();
		
		Thread.sleep(3000);
		
		dr.manage().window().maximize();

		System.out.println(dr.getCurrentUrl());
		
		Dimension d =new Dimension(700, 800);
		
	    dr.manage().window().setSize(d);
	    
	    System.out.println(dr.manage().window().getSize());
	    
	    Thread.sleep(30000);
	    
	    dr.quit();
		

		
	}

}
