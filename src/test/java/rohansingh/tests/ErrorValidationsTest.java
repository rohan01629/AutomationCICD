package rohansingh.tests;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import rohansingh.TestComponents.Retry;



import io.github.bonigarcia.wdm.WebDriverManager;
import rohansingh.TestComponents.BaseTest;
import rohansingh.pageobjects.CartPage;
import rohansingh.pageobjects.CheckoutPage;
import rohansingh.pageobjects.ConfirmationPage;
import rohansingh.pageobjects.LandingPage;
import rohansingh.pageobjects.ProductCatalogue;

public class  ErrorValidationsTest extends BaseTest {

	
	@Test(groups = {"ErrorHandling"},retryAnalyzer=Retry.class)
	
	public void LoginErrorValidation() throws InterruptedException, IOException {
		// TODO Auto-generated method stub

		String productName = "ZARA COAT 3";
		landingPage.loginApplication("rahulsingh12@gmail.com", "Rahul007761");
		Assert.assertEquals("Incorrect email  password", landingPage.getErrorMessage());
		
		
	}
@Test
	
	public void ProductErrorValidation() throws InterruptedException, IOException {
		// TODO Auto-generated method stub

		String productName = "ZARA COAT 3";
		ProductCatalogue productCatalogue = landingPage.loginApplication("rahulsingh12@gmail.com", "Rahul@7761");
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage = productCatalogue.goToCartPage();		
		Boolean match = cartPage.VerifyProductDisplay("ZARA COAT 33");
		Assert.assertFalse(match);
		
		
	}

}