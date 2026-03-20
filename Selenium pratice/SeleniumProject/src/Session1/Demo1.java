package Session1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class Demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    WebDriver dr=new ChromeDriver();
	dr.get("https://www.google.com/");
	dr.getTitle();
	dr.manage().window().maximize();
	dr.manage().window().minimize();
	dr.quit();
	
	}

}
