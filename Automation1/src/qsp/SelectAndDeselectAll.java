package qsp;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectAndDeselectAll {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("file:///C:/Users/User/Desktop/selenium%20c.html");
	WebElement mtrListBox = driver.findElement(By.id("mtr"));
    Select s = new Select(mtrListBox);
	List<WebElement> alloptions = s.getOptions();
	int count = alloptions.size();
	 for(int i=0; i<count;i++) {
	    Thread.sleep(3000);
	    s.selectByIndex(i);
	    }
	       Thread.sleep(3000);
	       s.deselectAll();
	       driver.quit();
		}

	}


