package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ExecutionControlTest {
@Test
public void testC() {
	System.out.println("Test C");
}
@Test
public void testA() {
	System.out.println("Test A");
}
@Test(invocationCount = 3)
public void testB() {
	System.out.println("Test B");
}

@Test
public void login() {
	System.out.println("logged in successfully");
}

@Test(dependsOnMethods = "login")
public void addToCart() {
	System.out.println("Added to cart successfully");
}
}
