package qsp;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSearchTextBoxPrintAllAutoSuggestionsWithoutFindElement {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.google.com/");
	driver.switchTo().activeElement().sendKeys("selenium");
	Thread.sleep(2000);
	List<WebElement> autoSugg = driver.findElements(By.xpath("//span[contains(text(),'selenium')]"));
	int count= 0;
	String st = "selenium rich foods";
	for(int i=0;i<autoSugg.size();i++) {
		String text = autoSugg.get(i).getText();
		if(text.equalsIgnoreCase(st)) {
			System.out.println("selenium rich foods is position:"+count);
		}else {
			count++;
			
		}
	}	
	
}
	}