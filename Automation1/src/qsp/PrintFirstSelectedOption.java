package qsp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class PrintFirstSelectedOption {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/User/Desktop/selenium%20c.html");
		WebElement slvListbox = driver.findElement(By.id("slv"));
		Select S = new Select(slvListbox);
		WebElement fsOption = S.getFirstSelectedOption();
		String text = fsOption.getText();
		System.out.println(text);
		driver.quit();
	}

	
}
