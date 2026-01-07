package ordercompletTest;

import org.testng.annotations.Test;

import base.BaseTest;
import commonActions.CommonActions;
import loginAndSignupActions.HomePage;
import loginAndSignupActions.LoginPage;
import loginAndSignupActions.OrderConfirmationPage;
import loginAndSignupActions.ShippingPage;

public class TestToVerifyTheOrderConfirmationPageFunctionality extends BaseTest {
	HomePage hp;
	LoginPage lp;
	CommonActions ca;
	ShippingPage sp;
	OrderConfirmationPage order;

	@Test(priority = 1)
	public void PrerequisiteFunctionality() {

		try {

			System.out.println("Test case Started");
			sp = new ShippingPage(driver);
			driver.get("https://www.app.staging.shipsticks.com/");

		} catch (Exception e) {
			System.out.println("Exception" + e.getMessage());
			e.printStackTrace();
			throw e;

		}
	}

	@Test(priority = 2)
	public void UserEditOrderPageFunctionality() throws InterruptedException {

		HomePage hp = new HomePage(driver);
		hp.Step1HomePage();

		LoginPage lp = new LoginPage(driver);

		lp.NavigateOnSignInAccountButton();
		Thread.sleep(10000);
		lp.EnterUserEmailAddress();
		Thread.sleep(5000);
		lp.EnterUserPassword();
		Thread.sleep(5000);
		lp.ClickOnLogInBtn();
		Thread.sleep(5000);

		ShippingPage sp = new ShippingPage(driver);
		sp.ShipmentBookingPageFuctionalityFlowStep3();

		OrderConfirmationPage order = new OrderConfirmationPage(driver);

		order.ClickOnTheUserEditOrderLink();
		Thread.sleep(5000);
	//	order.ClickOnTheSkipTourButton();
		//Thread.sleep(5000);

	}

}
