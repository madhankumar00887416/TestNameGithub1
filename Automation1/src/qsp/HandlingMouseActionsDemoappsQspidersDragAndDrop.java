package qsp;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingMouseActionsDemoappsQspidersDragAndDrop {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://demoapps.qspiders.com/");
	Thread.sleep(2000);
    driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
    Thread.sleep(2000);
    driver.findElement(By.xpath("//section[text()='Mouse Actions']")).click();
    Thread.sleep(2000);
    driver.findElement(By.xpath("//section[text()='Drag & Drop']")).click();
    Thread.sleep(2000);
    driver.findElement(By.linkText("Drag Multiple")).click();
    Thread.sleep(2000);
    Actions a = new Actions(driver);
   List<WebElement> draggables = driver.findElements(By.className("draggable-elemment"));
   WebElement mobile = driver.findElement(By.xpath("//div[text()='Mobile Accessories']"));
   Thread.sleep(2000);
   WebElement laptop = driver.findElement(By.xpath("//div[text()='Laptop Accessories']"));
   for(WebElement dragg:draggables) {
	   String text = dragg.getText();
	   if(text.contains("mobile")) {
		   a.dragAndDrop(dragg, mobile).perform();
	   }else if (text.contains("laptop"))
	   {
		   a.dragAndDrop(dragg, laptop).perform();
	   }
   }
   
   
   
   
   
   
   
  
    
	}

}

