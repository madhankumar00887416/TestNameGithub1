package qsp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintFontSizeAndTypde {

	public static void main(String[] args) {
	WebDriver driver= new ChromeDriver();
	driver.get("https://www.facebook.com/");
	driver.findElement(By.linkText("Forgotten password?")).getCssValue("font-size");
	driver.findElement(By.linkText("Forgotten password?")).getCssValue("font-type");
	System.out.println("size");
	System.out.println("type");
	driver.quit();
	
	}

}
