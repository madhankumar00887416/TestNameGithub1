package qsp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
   public class DateOfBirth {
   public static void main(String[] args) throws InterruptedException {
   WebDriver driver= new ChromeDriver();
   driver.get("https://www.facebook.com/");
   driver.findElement(By.linkText("Create new account")).click();
   Thread.sleep(1000);
   WebElement day = driver.findElement(By.id("day"));
   Select S1 = new Select(day);
   S1.selectByValue("22");
   Thread.sleep(1000);
   WebElement month = driver.findElement(By.id("month"));
   Select S2 = new Select(month);
   S2.selectByIndex(8);
   Thread.sleep(1000);
   WebElement year = driver.findElement(By.id("year"));
   Select S3 = new Select(year);
   S3.selectByVisibleText("2000");
   Thread.sleep(1000);
   driver.quit();
	}
	
}

