package qsp;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingTabsWithoutQuitUsingItterator {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://online.actitime.com/ssandeep/login.do");
		driver.findElement(By.linkText("actiTIME Inc.")).click();
		Set<String> tabs = driver.getWindowHandles();
		Iterator<String> i=tabs.iterator();
		while(i.hasNext()) {
		String windowId = i.next();
		driver.switchTo().window(windowId);
		Thread.sleep(2000);
		driver.close();
			
		}	
		
	}

}
