package qsp;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChildWindowPopupPrintTheAddressDummySoftware {

	public static void main(String[] args) {
    WebDriver driver = new ChromeDriver();
    driver.get("https://www.dummysoftware.com/popupdummy_testpage.html");
    Set<String> allwh = driver.getWindowHandles();
    int count = allwh.size();
    System.out.println(count);
    for(String wh:allwh) {
    	System.out.println(wh);
    }
    driver.quit();
	}

}
