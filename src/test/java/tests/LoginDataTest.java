package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class LoginDataTest {
WebDriver driver;   // a holder named driver, empty for now (null)
@BeforeMethod (alwaysRun = true)
@Parameters({"baseUrl"})
public void setUp(@Optional("https://www.saucedemo.com")String baseUrl) {
	driver = new ChromeDriver();  // opens Chrome and puts its control into the holder
	driver.get(baseUrl);
}

@AfterMethod(alwaysRun = true)
public void tearDown() {
	if(driver!= null) {
		driver.quit();
	}
		
	}
	@DataProvider(name = "loginData")
	public Object[][] loginData() {
	    return new Object[][] {
	    	{"standard_user", "secret_sauce", ""},
            {"locked_out_user", "secret_sauce", "locked out"},
            {"standard_user", "wrong_password", "do not match"},
            {"", "secret_sauce", "Username is required"},
            {"standard_user", "", "Password is required"}
        };
	}
	@Test(dataProvider = "loginData")
	public void loginTest(String username, String password, String expectedError) {
	    driver.findElement(By.id("user-name")).sendKeys(username);
	    driver.findElement(By.id("password")).sendKeys(password);
	    driver.findElement(By.id("login-button")).click();

	    if (expectedError.isEmpty()) {
	        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"),
	                "Expected to be logged in as '" + username + "' but URL was: " + driver.getCurrentUrl());
	    } else {
	        String actualError = driver.findElement(By.cssSelector("[data-test='error']")).getText();
	        Assert.assertTrue(actualError.contains(expectedError),
	                "Error message for user '" + username + "' was: " + actualError);
	    }
	}
	}

