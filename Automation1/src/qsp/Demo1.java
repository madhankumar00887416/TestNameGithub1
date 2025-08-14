package qsp;

import org.openqa.selenium.chrome.ChromeDriver;

public class Demo1 {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		Thread.sleep(2000);
		String title = driver.getTitle();
		System.out.println(title);
		 String url = driver.getCurrentUrl();
		 System.out.println(url);
		driver.navigate().to("https://www.gmail.com");
		Thread.sleep(1000);
		driver.navigate().back();
		driver.navigate().forward();
		driver.quit();
	}
}
