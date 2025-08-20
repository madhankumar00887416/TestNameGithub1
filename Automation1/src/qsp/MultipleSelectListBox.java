package qsp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class MultipleSelectListBox {

	public static void main(String[] args) throws InterruptedException {
		
	WebDriver driver = new ChromeDriver();
	driver.get("file:///C:/Users/User/Desktop/selenium%20c.html");
	WebElement mtrListBox = driver.findElement(By.id("mtr"));
	Select S = new Select(mtrListBox);
	S.selectByIndex(0);
	S.selectByValue("v");
	S.selectByVisibleText("dosa");
	Thread.sleep(1000);
	S.deselectByIndex(2);
	S.deselectByValue("d");
	S.deselectByVisibleText("idly");
	System.out.println(S.isMultiple());
	
	}

}

