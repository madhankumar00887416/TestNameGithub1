package qsp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class VerifyAlignment{
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://online.actitime.com/ssandeep/login.do");
		int X1=driver.findElement(By.id("username")).getLocation().getX();
		int X2=driver.findElement(By.name("pwd")).getLocation().getX();
		if(X1==X2) {
			System.out.println("username and pwd textbox are properly aligned and pass");
		}else {
			System.out.println("username and pwd textbox are not properly aligned and fail");
		}
		driver.quit();
	}

}
