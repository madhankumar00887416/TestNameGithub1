package qsp;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingTabsWithoutQuit {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://online.actitime.com/ssandeep/login.do");
	driver.findElement(By.linkText("actiTIME Inc.")).click();
	Set<String> allTabs = driver.getWindowHandles();
	for(String tab:allTabs) {
	driver.switchTo().window(tab);
	Thread.sleep(2000);
	driver.close();
	}
	  
	    
	    
	}

}
