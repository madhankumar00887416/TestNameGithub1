package qsp;

import java.util.Scanner;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChildWindowPopupCloseWindowsExceptSpecificWindow {

	public static void main(String[] args) {
		System.out.println("Enter the title of window to be closed");
		Scanner sc = new Scanner(System.in);
	    String eTitle = sc.nextLine();
	    WebDriver driver = new ChromeDriver();
		driver.get("https://www.dummysoftware.com/popupdummy_testpage.html");
	    Set<String> allwh = driver.getWindowHandles();
	    for(String wh:allwh) {
		driver.switchTo().window(wh);
	    String aTitle = driver.getTitle();
	    if(!(aTitle.equals(eTitle))) {
	    	driver.close();
	    }
			    }	

	}

}
