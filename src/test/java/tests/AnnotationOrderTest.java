package tests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AnnotationOrderTest {
@BeforeSuite
public void beforeSuite() {
	System.out.println("Once before Suite");
}
@BeforeTest 
public void beforeTest() {
	System.out.println("once per <test> tag in testng.xml"); 
}
  @BeforeClass
  public void beforeClass() {
		System.out.println("once per class");
  }
    @BeforeMethod 
    public void beforeMethod() {
    	System.out.println("before EACH @Test method"); 
    } 
      @Test
      public void testOne() {
    	  System.out.println("Test one");
      }
      
      @Test
      public void testTwo() {
    	  System.out.println("Test two");
      }
      
    @AfterMethod
    public void afterMethod() {
    	System.out.println("after EACH @Test method"); 
    } 
  @AfterClass 
  public void afterClass() {
		System.out.println("once per class");
  }
@AfterTest
public void afterTest() {
	System.out.println("after class");
}
@AfterSuite
public void afterSuite() {
	System.out.println("after suite");
}
}
