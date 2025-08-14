package qsp;

import java.awt.Desktop.Action;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingScrollBarAssignment {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://indianexpress.com/");
	Thread.sleep(2000);	
    Actions a = new Actions(driver);
    a.scrollByAmount(0, 5000).perform();
 
	}

}
