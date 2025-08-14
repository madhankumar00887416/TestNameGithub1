package qsp;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingMouseActionsDoubleClick {

	public static void main(String[] args) throws InterruptedException {
    WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    driver.get("https://www.vtiger.com/");
    Thread.sleep(2000);
    WebElement target = driver.findElement(By.xpath("//span[text()=' Login']"));
    Actions a = new Actions(driver);
    a.doubleClick(target).perform();
    WebElement signpage = driver.findElement(By.xpath("//button[text()='Sign in']"));
    String st = "Sign in";
    if(signpage.equals(st)) {
    	System.out.println("login page is displayed");
    }
    else {
    	System.out.println("login page is not displayed");
    }
    
	}

}
