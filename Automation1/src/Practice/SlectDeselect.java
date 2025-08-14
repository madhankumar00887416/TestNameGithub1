package Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SlectDeselect {

	public static void main(String[] args) throws InterruptedException {
WebDriver driver=new ChromeDriver();
driver.get("file:///C:/Users/User/Desktop/mtr.html");
WebElement mtrlistbox = driver.findElement(By.id("mtr"));
Select s=new Select(mtrlistbox);
List<WebElement> alloptions = s.getOptions();
int count=alloptions.size();
Thread.sleep(1000);
for(int i=0;i<count;i++) {
	Thread.sleep(1000);
	s.selectByIndex(i);	
}
List<WebElement> options = s.getAllSelectedOptions();
for(WebElement option:options)
	System.out.println(option.getText());
Thread.sleep(1000);
s.deselectAll();
Thread.sleep(1000);
driver.close();


	}

}
