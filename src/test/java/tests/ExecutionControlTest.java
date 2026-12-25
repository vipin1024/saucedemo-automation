package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ExecutionControlTest {
@Test
public void testC() {
	System.out.println("Test C");
}
@Test(groups = {"regression"})
public void testA() {
	System.out.println("Test A");
}
@Test(groups = {"regression"})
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
