package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TitleTest {
WebDriver driver;
@BeforeMethod (alwaysRun = true)
public void setup() {
	driver = new ChromeDriver();
	driver.manage().window().maximize();
}
@Test (groups = "smoke")
public void verifyHomepageTitle() {
	driver.get("https://www.saucedemo.com/");
	String Title = driver.getTitle();
	System.out.println("title is: "+Title);
	Assert.assertTrue(Title.contains("Swag Labs"), "Unexpected Title "+Title);
	}


@Test(groups = {"smoke", "regression"})
public void verifyLoginButtonText() {
    driver.get("https://www.saucedemo.com");
    WebElement loginButton = driver.findElement(By.id("login-button"));
    String buttonText = loginButton.getDomAttribute("value");
    Assert.assertEquals(buttonText, "Login");
}
@AfterMethod (alwaysRun = true)
public void tearDown() {
	driver.quit();
	
}
}
