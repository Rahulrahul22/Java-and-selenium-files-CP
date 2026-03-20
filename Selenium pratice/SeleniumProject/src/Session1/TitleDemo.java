package Session1;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TitleDemo {
	public static void main(String[] args) throws InterruptedException {
		WebDriver tr =new FirefoxDriver();
		tr.get("https://workspace.google.com/intl/en-US/gmail/");
//		String str=tr.getTitle();
//		System.out.println(str);
		System.out.println(tr.getTitle());
		System.out.println(tr.getCurrentUrl());
		System.out.println(tr.getPageSource());
		System.out.println(tr.manage().window().getSize());
		tr.manage().window().maximize();
		System.out.println(tr.manage().window().getSize());
		Dimension d =new Dimension(500, 600);
	    tr.manage().window().setSize(d);
	    System.out.println(tr.manage().window().getSize());
	    Thread.sleep(3000);
	    tr.close();
	}


}
