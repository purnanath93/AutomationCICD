package rahulshettyacademy.tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckoutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.OrderPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;
import rahulshettyacademy.testcomponents.BaseTest;

public class SubmitOrderTest extends BaseTest {
	// String productname = "ZARA COAT 3";

	@Test(dataProvider = "getData", groups = "Purchase")
	public void submitOrder(HashMap<String, String> input) throws IOException {

		LandingPage landingPage = launchApplication();
		landingPage.loginApplication(input.get("email"), input.get("password"));

		ProductCatalogue productcatalogue = new ProductCatalogue(driver);

		List<WebElement> products = productcatalogue.getProductList();

		productcatalogue.addProductToCart(input.get("product"));

		productcatalogue.goToCartPage();

		CartPage cartpage = new CartPage(driver);

		Boolean match = cartpage.VerifyProductDisplay(input.get("product"));

		Assert.assertTrue(match);

		CheckoutPage checkoutpage = cartpage.goToCheckout();

		checkoutpage.selectCountry();

		ConfirmationPage confirmationpage = checkoutpage.submitOrder();

		String confirmMessage = confirmationpage.getConfirmationMessage();

		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));

	}

	/*
	 * @Test(dependsOnMethods = {"submitOrder"})
	 * 
	 * public void OrderHistoryTest() { ProductCatalogue productCatalogue =
	 * landingPage.loginApplication(email,password); OrderPage orderspage =
	 * productCatalogue.goToOrdersPage();
	 * Assert.assertTrue(orderspage.VerifyOrderDisplay(productname)); }
	 */
	
	
	
	@DataProvider
	public Object[][] getData() throws IOException {
		/*
		 * HashMap<String, String> map = new HashMap<String, String>(); map.put("mail",
		 * "vbspurnanath@gmail.com"); map.put("password", "Voonna09");
		 * map.put("product", "ADIDAS ORIGINAL");
		 */

		List<HashMap<String,String>> data =getJsonDataToMap(System.getProperty("user.dir") + "\\src\\test\\java\\rahulshetty\\data\\PurchaseOrder.json");

		return new Object[][] { { data.get(0) } };

	}

	/*
	 * @DataProvider public Object[][] getData() { return new Object[][] { {
	 * "vbspurnanath@gmail.com", "Voonna09", "ADIDAS ORIGINAL" }}; }
	 */
}
