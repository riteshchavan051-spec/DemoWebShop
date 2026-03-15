package tests;

import base.BaseTest;
import pages.CheckoutPage;

import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest{

@Test
public void checkoutTest(){

CheckoutPage cp = new CheckoutPage(driver);
cp.checkout();

}

}