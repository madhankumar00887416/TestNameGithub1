package com.actime.testscript;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.actitime.generic.BaseClass;
import com.actitime.generic.FileLib;
import com.actitime.pom.HomePage;
import com.actitime.pom.TaskListPage;

@Listeners(com.actitime.generic.ListenerImplementation.class)
public class CustomerModule extends BaseClass {
	
	@Test
	public void testCreateCustomer() throws EncryptedDocumentException, IOException {
	 Reporter.log("CreateCustomer", true);	
	 FileLib f = new FileLib();
	String expectedCustomer = f.getExcelData("CreateCustomer",1,3);
	String customerDescription = f.getExcelData("CreateCustomer", 1, 4);
	HomePage h = new HomePage(driver);
	h.setTasksTab();
	TaskListPage t = new TaskListPage(driver);
	t.getAddNewBtn().click();
	t.getAddNewCustomerOpt().click();
	t.getCustomerNameTbx().sendKeys(expectedCustomer);
	t.getCustomerDescriptionTbx().sendKeys(customerDescription);
	t.getSelectCustomerDD().click();
	t.getOurCompanyOption().click();
	t.getCreateCustomerBtn().click();
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.textToBePresentInElement(t.getActualCustomerCreated(), customerDescription));
	String actualCustomer = t.getActualCustomerCreated().getText();
	Assert.assertEquals(actualCustomer, expectedCustomer);
	}

}

