package qsp;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestMethodCls {
	@Test
	public void ValidLogin() {
	WebDriver driver = new ChromeDriver();
	driver.get("https://online.actitime.com/ssandeep/login.do");
	LoginPage l = new LoginPage(driver);
	l.SetLogin("admin", "manager");	
	}
	
}
