package Session1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class NavigateMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 WebDriver dr=new ChromeDriver();
			dr.get("https://ess.changepond.com/");
//			dr.navigate().back();
			Thread.sleep(3000);
			
//			WebDriver tr =new FirefoxDriver();
			dr.get("https://www.google.com/");
//			dr.close();
			dr.navigate().back();
//			dr.navigate().forward();
//			dr.navigate().refresh();

	}

}
