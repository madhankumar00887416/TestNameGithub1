package qsp;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MtrListBoxSpecificOptionsLastBeforeElementAssignment {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("file:///C:/Users/User/Desktop/selenium%20c.html");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	WebElement mtrListBox = driver.findElement(By.id("mtr"));
	Select s = new Select(mtrListBox);
	Thread.sleep(2000);
	List<WebElement> alloptions = s.getOptions();
	int count = alloptions.size()-2;
	s.selectByIndex(count);  
	Thread.sleep(2000);
	WebElement ele = alloptions.get(count);
	String text = ele.getText();
	System.out.println(text);	
	driver.quit();
	}

}
