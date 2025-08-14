package qsp;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class PrintAllSelectedOptions {

	   public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/User/Desktop/selenium%20c.html");
		WebElement slvListBox = driver.findElement(By.id("slv"));
		Select S= new Select(slvListBox);
	    List<WebElement> allSoptions = S.getAllSelectedOptions();
	    int count =allSoptions.size();
	    System.out.println(count);for(int i=0;i<count;i++) {
	    String text = allSoptions.get(i).getText();
	    System.out.println(text);
	    }
	    Thread.sleep(2000);  
	    S.deselectAll();
	    driver.quit();
	}

}

