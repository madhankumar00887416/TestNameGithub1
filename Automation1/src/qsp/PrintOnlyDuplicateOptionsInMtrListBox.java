package qsp;

import java.time.Duration;
import java.util.HashSet;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class PrintOnlyDuplicateOptionsInMtrListBox {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("file:///C:/Users/User/Desktop/selenium%20c.html");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	WebElement mtrListBox = driver.findElement(By.id("mtr"));
	Select s = new Select(mtrListBox);
	Thread.sleep(2000);
	List<WebElement> alloptions = s.getOptions();
     HashSet<String> h = new HashSet<String>();
     for(int i=0;i<alloptions.size();i++) {
	String text = alloptions.get(i).getText();
	if(!h.add(text)) {
		System.out.println(text);
	}
	}
	}
}
