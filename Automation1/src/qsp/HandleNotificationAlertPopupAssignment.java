package qsp;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class HandleNotificationAlertPopupAssignment {

	public static void main(String[] args) throws InterruptedException {
    ChromeOptions options= new ChromeOptions();
    options.addArguments("--disable-notifications");
    WebDriver driver = new ChromeDriver(options);
    driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://www.pib.gov.in/indexd.aspx");
	Thread.sleep(2000);
	driver.switchTo().alert().accept();
    Thread.sleep(2000);
    WebElement GOILinks = driver.findElement(By.xpath("//h4[text()='GOI Links']"));
    Thread.sleep(2000);
    Actions a = new Actions(driver);
    a.scrollToElement(GOILinks).perform();
    driver.findElement(By.linkText("Ministry of Information and Broadcasting")).click();
    Thread.sleep(2000);
    driver.switchTo().alert().accept();
    Set<String> allwh = driver.getWindowHandles();
    Iterator<String> i = allwh.iterator();
    String pwh = i.next();
    String child = i.next();
    driver.switchTo().window(child);
    Thread.sleep(2000);
	String title = driver.getTitle();
	System.out.println(title);
	driver.quit(); 
  
	}

}
