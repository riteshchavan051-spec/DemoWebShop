package tests;

import base.BaseTest;
import pages.ProductPage;

import org.testng.annotations.Test;

public class AddToCartTest extends BaseTest{

@Test
public void addCartTest(){

ProductPage pp = new ProductPage(driver);
pp.addProduct();

}

}