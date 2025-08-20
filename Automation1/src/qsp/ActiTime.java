package qsp;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ActiTime {

	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://online.actitime.com/ssandeep/login.do");
	String tagName = driver.findElement(By.id("toPasswordRecoveryPageLink")).getTagName();
	String attribute = driver.findElement(By.id("toPasswordRecoveryPageLink")).getAttribute("href");
	System.out.println(tagName);
	System.out.println(attribute);
	

	}

}
