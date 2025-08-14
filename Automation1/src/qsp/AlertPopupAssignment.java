package qsp;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByLinkText;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AlertPopupAssignment {
	public static void main(String[] args)  {
    WebDriver driver = new ChromeDriver();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    driver.get("https://demo.automationtesting.in/Alerts.html");
    driver.findElement(By.xpath("//a[.='Alert with OK & Cancel ']")).click();
    driver.findElement(By.xpath("//button[@class='btn btn-primary']")).click();
	driver.switchTo().alert().dismiss();
    boolean res = driver.findElement(By.id("demo")).isDisplayed();
	if(res==true) {
		System.out.println("you press cancel is displayed");
	}else {
		System.out.println("you press cancel is not displayed");
	}	
 }
}
