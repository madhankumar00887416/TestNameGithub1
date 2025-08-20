package TestNGClass;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DemoTestNG {
	@Test
	public void demo(){
		Reporter.log("welcome to TestNG", true);
		Reporter.log("hi", true);
		Reporter.log("bye", false);
		Reporter.log("hello");
		System.out.println("welcome");
		
	}
}