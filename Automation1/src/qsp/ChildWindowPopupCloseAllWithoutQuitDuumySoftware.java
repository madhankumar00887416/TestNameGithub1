package qsp;

import java.util.Set;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChildWindowPopupCloseAllWithoutQuitDuumySoftware {

	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.dummysoftware.com/popupdummy_testpage.html");
	Set<String> allwh = driver.getWindowHandles();
	for(String wh:allwh) {
	driver.switchTo().window(wh);
    driver.close();
   }
	     
	}

}
