package qsp;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

public class Baseclass {
	public static WebDriver driver;
	@BeforeTest
	public void openBrowser() {
		Reporter.log("OpenBrowser", true);
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://online.actitime.com/ssandeep/login.do");
	}
	@AfterTest
	public void CloseBrowser() {
		Reporter.log("CloseBrowswer", true);
		driver.close();
	}
	@BeforeMethod
	public void Login() {
		Reporter.log("Login", true);
		driver.findElement(By.id("username")).sendKeys("admin");;
		driver.findElement(By.name("pwd")).sendKeys("manager");;
		driver.findElement(By.xpath("//div[.='Login ']")).click();

	}
	@AfterMethod
	public void Logout() {
		Reporter.log("Logout", true);
		driver.findElement(By.id("logoutLink")).click();

	}

}
