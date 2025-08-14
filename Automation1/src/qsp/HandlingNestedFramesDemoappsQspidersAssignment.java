package qsp;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingNestedFramesDemoappsQspidersAssignment {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://demoapps.qspiders.com/");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
    Thread.sleep(2000);
    driver.findElement(By.xpath("//section[text()='Frames']")).click();
    Thread.sleep(2000);
    driver.findElement(By.xpath("//section[text()='iframes']")).click();
    Thread.sleep(2000);
    driver.findElement(By.xpath("//a[text()='Nested iframe']")).click();
	
}
}