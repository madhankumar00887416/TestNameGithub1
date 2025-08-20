package qsp;

import java.util.HashSet;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class PrintUniqueOptions {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/User/Desktop/selenium%20c.html");
		WebElement mtrListBox = driver.findElement(By.id("mtr"));
	    Select S = new Select(mtrListBox);
	    List<WebElement> allOptions = S.getOptions();
	    HashSet<String> h=new HashSet<String>();
	    for(int i=0; i<allOptions.size();i++) {
		String text = allOptions.get(i).getText();
		 h.add(text);
	   }
	    for(String value: h) {
	    	System.out.println(value);
	    }
	     
	     driver.quit();  
	    	
	}
	

}
