package qsp;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingScrollToParticularElement {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://indianexpress.com/");
     int y = driver.findElement(By.xpath("(//a[text()='Bollywood'])[1]")).getLocation().getY();
     JavascriptExecutor j=(JavascriptExecutor)driver;
     j.executeScript("window.scrollBy(0,"+y+")");
     
	}

}
