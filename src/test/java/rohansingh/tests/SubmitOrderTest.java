package rohansingh.tests;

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
import org.testng.AssertJUnit;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import rohansingh.TestComponents.BaseTest;
import rohansingh.pageobjects.CartPage;
import rohansingh.pageobjects.CheckoutPage;
import rohansingh.pageobjects.ConfirmationPage;
import rohansingh.pageobjects.LandingPage;
import rohansingh.pageobjects.OrderPage;
import rohansingh.pageobjects.ProductCatalogue;

public class  SubmitOrderTest extends BaseTest {

	String productName = "ZARA COAT 3";
	@Test(dataProvider="getData",groups= {"Purchase"})
	
	public void submitOrder(HashMap<String,String>input) throws InterruptedException, IOException {
		// TODO Auto-generated method stub

		
		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"),input.get("password"));
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("product"));
		CartPage cartPage = productCatalogue.goToCartPage();
		
		
		Boolean match = cartPage.VerifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		CheckoutPage checkoutPage=cartPage.goToCheckout();
		checkoutPage.selectCountry("india");
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER"));
		
	}
	@Test(dependsOnMethods = {"submitOrder"})
	
	public void OrderHistoryTest()
	{
		//"ZARA COAT 3";
		ProductCatalogue productCatalogue = landingPage.loginApplication("rahulsingh12@gmail.com", "Rahul@7761");
		OrderPage ordersPage = productCatalogue.goToOrdersPage();
		Assert.assertTrue(ordersPage.VerifyOrderDisplay(productName));
		
	}
	
	public String getScreenshot(String testCaseName) throws IOException
	{
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir")+"//reports//"+testCaseName+".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir")+"//reports"+testCaseName + ".png";
	}
	
	//extent reports-
	@DataProvider
	public Object[][] getData() throws IOException {
//	    HashMap<String,String> map = new HashMap<String,String>();
//	    map.put("email", "rahulsingh12@gmail.com");
//	    map.put("password", "Rahul@7761");
//	    map.put("product","ZARA COAT 3");
//
//	    HashMap<String,String> map1 = new HashMap<String,String>();
//	    map1.put("email", "rohan321@gmail.com"); // ✅ Use map1 correctly
//	    map1.put("password", "Singh@123");
//	    map1.put("product","ADIDAS ORIGINAL");

		
		
		   List<HashMap<String,String>> data=getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\rohansinghmy\\data\\PurchaseOrder.json");
	    return new Object[][] { {data.get(0)}, {data.get(1)} };
	}

	//@DataProvider
	//public Object[][] getData() throws IOException {
//	    HashMap<String,String> map = new HashMap<String,String>();
//	    map.put("email", "rahulsingh12@gmail.com");
//	    map.put("password", "Rahul@7761");
//	    map.put("product","ZARA COAT 3");
//
//	    HashMap<String,String> map1 = new HashMap<String,String>();
//	    map1.put("email", "rohan321@gmail.com"); // ✅ Use map1 correctly
//	    map1.put("password", "Singh@123");
//	    map1.put("product","ADIDAS ORIGINAL");


}