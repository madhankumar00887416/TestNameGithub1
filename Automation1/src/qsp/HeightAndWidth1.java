package qsp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HeightAndWidth1 {
	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://online.actitime.com/ssandeep/login.do");
	 WebElement username = driver.findElement(By.id("username"));
	WebElement pwd = driver.findElement(By.name("pwd"));

	int uh = username.getSize().getHeight();
	int uw = username.getSize().getWidth();
	int ph = pwd.getSize().getHeight();
	int pw = pwd.getSize().getWidth();
	if(uh==ph&&uw==pw) {
	System.out.println("Height and Width of username and pwd is same and pass");
	}else {
		System.out.println("Heightand Width of username and pwd is not dsame and fail");
	}
	driver.quit();
	
	}
		
	}


