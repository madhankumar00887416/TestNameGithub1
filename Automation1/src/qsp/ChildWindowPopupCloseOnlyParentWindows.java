package qsp;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChildWindowPopupCloseOnlyParentWindows {

	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.dummysoftware.com/popupdummy_testpage.html");
	String pwh = driver.getWindowHandle();
	driver.close();
	}

}
