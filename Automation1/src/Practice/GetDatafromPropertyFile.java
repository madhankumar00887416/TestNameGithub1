package Practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetDatafromPropertyFile {

	public static void main(String[] args) throws IOException, InterruptedException {
    FileInputStream fis=new FileInputStream("./data/commondata.property");
    Properties p=new Properties();
    p.load(fis);
    String url = p.getProperty("url");
    String un = p.getProperty("un");
    String pwd = p.getProperty("pwd");
    WebDriver driver=new ChromeDriver();
    driver.get(url);
    Thread.sleep(1000);
    driver.switchTo().activeElement().sendKeys(un);
    Thread.sleep(1000);
    driver.findElement(By.name("pwd")).sendKeys(pwd+Keys.ENTER);
    Thread.sleep(2000);
 
	}

}
