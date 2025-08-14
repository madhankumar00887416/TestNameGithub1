package qsp;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChildWindowPopupCloseAllChildWindows {

	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.dummysoftware.com/popupdummy_testpage.html");
	String pwh = driver.getWindowHandle();
	Set<String> allwh = driver.getWindowHandles();
    for(String wh:allwh) {
	driver.switchTo().window(wh);
    if(pwh.equals(wh)) {
    	
    }
    else {
    	driver.close();
    }
	    }
	     
	}

}
