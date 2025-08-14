package qsp;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MainmethodCls {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://online.actitime.com/ssandeep/login.do");
		LoginPage1 l = new LoginPage1(driver);
		l.SetLogin("admin", "manager");
	}

}
