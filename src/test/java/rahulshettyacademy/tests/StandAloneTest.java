package rahulshettyacademy.tests;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckoutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.OrderPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class StandAloneTest extends BaseTest{
		String productName="ZARA COAT 3";

		@Test(dataProvider="getData", groups= {"Purchase"})
		//public void submitorder(String email, String password, String productName) throws IOException 
		public void submitorder(HashMap<String, String> input) throws IOException 
		{
			//String productName="ZARA COAT 3";
			// LandingPage landingPage = launchApplication();		
			ProductCatalogue productCatalogue=landingPage.loginApplication(input.get("email"), input.get("password"));
			List<WebElement> products=productCatalogue.getProductList();	
			productCatalogue.addProductToCart(input.get("product"));
			CartPage cartPage=productCatalogue.goToCartPage();
			
			Boolean match=cartPage.VerifyProductDisplay(input.get("product"));
			Assert.assertTrue(match);
			CheckoutPage checkoutPage=cartPage.goToCheckout();		
			checkoutPage.selectCountry("india");
			ConfirmationPage confirmationPage=checkoutPage.submitOrder();
			
			String confirmMessage=confirmationPage.getConfirmationMessage();
			Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		
		}
		
		@Test(dependsOnMethods= {"submitorder"})
		//to verify ZARA COAT 3 is displaying in order page.
		public void OrderHistoryTest()
		{
			ProductCatalogue productCatalogue=landingPage.loginApplication("smartysam1995@gmail.com", "Password@00");
			OrderPage orderPage=productCatalogue.goToOrdersPage();
			Assert.assertTrue(orderPage.VerifyOrderDisplay(productName));

		}
		
		
		@DataProvider
		public Object[][] getData() throws IOException
		{
//			HashMap<String,String> map= new HashMap<String, String>();
//			map.put("email", "smartysam1995@gmail.com");
//			map.put("password", "Password@00");
//			map.put("product", "ZARA COAT 3");
//			
//			HashMap<String,String> map1= new HashMap<String, String>();
//			map1.put("email", "akikokaitaro@gmail.com");
//			map1.put("password", "Password@00");
//			map1.put("product", "ADIDAS ORIGINAL");

			//return new Object[][] {{"smartysam1995@gmail.com", "Password@00", "ZARA COAT 3"},{"akikokaitaro@gmail.com", "Password@00", "ADIDAS ORIGINAL"}};
			
			List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\rahulshettyacademy\\data\\purchaseOrder.json");
			return new Object[][] {{data.get(0)},{data.get(1)}};
		
		}

}


