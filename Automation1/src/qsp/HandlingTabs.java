package qsp;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingTabs {

	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://online.actitime.com/ssandeep/login.do");
	driver.findElement(By.linkText("actiTIME Inc.")).click();
    Set<String> allTabs = driver.getWindowHandles();
    int count = allTabs.size();
    System.out.println(count);
    for(String tab:allTabs)
    {
    	System.out.println(tab);
    }
    driver.quit();
    
	}
}

