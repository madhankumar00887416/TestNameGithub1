package qsp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintxAxis {

	public static void main(String[] args) {
	WebDriver driver= new ChromeDriver();
	driver.get("https://online.actitime.com/ssandeep/login.do");
	WebElement login = driver.findElement(By.id("loginButton"));
	int x=login.getLocation().getX();
	int y=login.getLocation().getY();
	System.out.println("xaxis of login button:"+x);
	System.out.println("y axis of login button"+y);
	driver.quit();
	
	}

}
