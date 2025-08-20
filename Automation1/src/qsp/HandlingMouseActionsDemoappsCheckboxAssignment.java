package qsp;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingMouseActionsDemoappsCheckboxAssignment {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver= new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://demoapps.qspiders.com/");
	Thread.sleep(2000);
    driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
    Thread.sleep(2000);
    driver.findElement(By.xpath("//section[text()='Check Box']")).click();
    Thread.sleep(2000);
    List<WebElement> allcheckboxes = driver.findElements(By.xpath("//input[@type='checkbox']"));
    for(WebElement checkbox:allcheckboxes) {
    	if(!checkbox.isSelected()) {
    	     checkbox.click();	
    	}

    }
     driver.quit();
	}

	
}
