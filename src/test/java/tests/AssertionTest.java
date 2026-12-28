package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertionTest {
	@Test
public void hardTest() {
	Assert.assertEquals(1 + 1, 3, "first check");
	System.out.println("after first");
	Assert.assertEquals("abc", "abd", "second check");
	System.out.println("after second");
}
	@Test
	public void softTest() {
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(1 + 1, 3, "first check");
		soft.assertEquals("abc", "abd", "second check");
		System.out.println("reached the end");
		soft.assertAll();
	}
}
