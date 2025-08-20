package qsp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyLoginButton {

	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.facebook.com/");
	boolean login = driver.findElement(By.xpath("//button[@value='1']")).isEnabled();
	if (login == true) {
		System.out.println("login button is diplayed and pass");
	}else {
		System.out.println("login button is not diplayed and fail");
	}
	driver.quit();

	}

}
