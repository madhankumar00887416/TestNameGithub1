package qsp;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ActiTimeReadLicenseArgeement {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));	
	driver.get("https://online.actitime.com/ssandeep/login.do");
	driver.findElement(By.id("username")).sendKeys("admin");
	Thread.sleep(2500);
	driver.findElement(By.name("pwd")).sendKeys("manager");
	Thread.sleep(2500);
	driver.findElement(By.id("loginButton")).click();
	Thread.sleep(2500);
	driver.findElement(By.xpath("(//div[@class='menu_icon']) [4]")).click();
	Thread.sleep(2500);
	driver.findElement(By.linkText("About your actiTIME")).click();
	Thread.sleep(2000);
	driver.findElement(By.linkText("Read Service Agreement")).click();
	Thread.sleep(2000);
	Set<String> handles = driver.getWindowHandles();
	Iterator<String> i = handles.iterator();
	String parentId = i.next();
	String childId = i.next();
	driver.switchTo().window(childId);
	Thread.sleep(2000);
	 List<WebElement> headings = driver.findElements(By.xpath("//h2"));
	System.out.println("Headings in Read service Agreement page");
	for(WebElement heading1:headings) {
	System.out.println(heading1.getText());
	}
	driver.switchTo().window(parentId);
	driver.close();
	driver.switchTo().window(childId);
	driver.close();
	
	}

}
