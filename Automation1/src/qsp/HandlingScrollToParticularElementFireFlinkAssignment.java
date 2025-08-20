package qsp;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandlingScrollToParticularElementFireFlinkAssignment {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.fireflink.com/");
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//h2[text()='Testimonials']")));
	driver.manage().window().maximize();
	Actions a = new Actions(driver);
	Thread.sleep(2000);
	WebElement frl = driver.findElement(By.xpath("//h2[text()='Testimonials']"));
	a.scrollToElement(frl).perform();
	
	}

}
