package qsp;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SpecificOptions {

	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("file:///C:/Users/User/Desktop/selenium%20c.html");
    WebElement mtrListBox = driver.findElement(By.id("mtr"));
    String st="idly";
    int size=0;
    Select S = new Select(mtrListBox);
     List<WebElement> allOptions = S.getOptions();
    int count=allOptions.size();
    
    for(int i= 0;i<count;i++) {
    	String text = allOptions.get(i).getText();
    	if(text.equals(st)) {
    		size++;
    	}
    }
    	
    if(size==0) {
    		System.out.println("this iteam not present");
    	}
    else if (size==1) {
    		System.out.println("this item is present onces");
    	}
    else {
    		System.out.println("this iteam is have a duplicate");
    	}
    
    
	}

}
