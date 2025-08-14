package qsp;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticWebContent {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/User/Desktop/selenium.html");
		List<WebElement> allcontent = driver.findElements(By.xpath("//td"));
		int count = allcontent.size();
		System.out.println(count);
		for(int i=0;i<count;i++) {
			String text = allcontent.get(i).getText();
			System.out.println(text);
		}
		driver.quit();
	}
}
