package qsp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AlphabeticalOrder {

	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("file:///C:/Users/User/Desktop/selenium%20c.html");
	WebElement mtrListbox = driver.findElement(By.id("mtr"));
	Select s = new Select(mtrListbox);
	List<WebElement> allOptions = s.getOptions();
	ArrayList<String> a = new ArrayList<String>();
	for(int i=0;i<allOptions.size();i++) {
	String text = allOptions.get(i).getText();
	a.add(text);	
	}
	Collections.sort(a);
	for(int i= 0; i<a.size();i++) {
		System.out.println(a.get(i));
	}
	driver.quit();
	
	}

	
}
