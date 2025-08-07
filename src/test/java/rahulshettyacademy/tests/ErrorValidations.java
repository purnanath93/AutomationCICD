package rahulshettyacademy.tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckoutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;
import rahulshettyacademy.testcomponents.BaseTest;
import rahulshettyacademy.testcomponents.Retry;

public class ErrorValidations extends BaseTest{

	@Test(groups = {"ErrorHandling"}, retryAnalyzer=Retry.class)
		public void LoginErrorValidation() throws IOException {
		
		String productName = "ZARA COAT 3";

		LandingPage landingPage = launchApplication();
		landingPage.loginApplication("purnanath@gmail.com", "Vonna09");
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());
	}
	
	@Test
	public void ProductErrorValidation() throws IOException {
	
	String productname = "ZARA COAT 3";

	LandingPage landingPage = launchApplication();
	landingPage.loginApplication("anshika@gmail.com", "Iamking009");
	
	

	ProductCatalogue productcatalogue = new ProductCatalogue(driver);

	List<WebElement> products = productcatalogue.getProductList();

	productcatalogue.addProductToCart(productname);

	productcatalogue.goToCartPage();

	CartPage cartpage = new CartPage(driver);

	Boolean match = cartpage.VerifyProductDisplay("ZARA COAT 33");

	Assert.assertTrue(match);


}


}
