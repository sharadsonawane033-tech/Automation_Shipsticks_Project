package loginTest;

import org.testng.annotations.Test;

import base.BaseTest;
import commonActions.CommonActions;
import loginAndSignupActions.HomePage;
import loginAndSignupActions.LoginPage;

public class TestToVerifyHomePageFunctionality extends BaseTest {

	HomePage hp;
	LoginPage lp;
	CommonActions ca;

	@Test(priority = 1)
	public void PrerequisiteFunctionality() {

		try {

			System.out.println("Test case Started");
			hp = new HomePage(driver);
			driver.get("https://www.app.staging.shipsticks.com/");

		} catch (Exception e) {
			System.out.println("Exception" + e.getMessage());
			e.printStackTrace();
			throw e;

		}

	}

	@Test(priority = 2)
	public void HomepageProductSearchFlow() throws InterruptedException {

		hp.EnterWhereFromAddress();
		Thread.sleep(5000);
		hp.EnterWhereToAddress();
		Thread.sleep(5000);
		hp.ClickOnTripTypeAddress();
		Thread.sleep(5000);
		hp.ClickOneWayTypeAddress();
		Thread.sleep(5000);
		hp.ClickOnGetStartedButton();
		Thread.sleep(3000);
		//System.out.println("Current URL: " + driver.getCurrentUrl());

		/*
		 * LoginPage lp = new LoginPage(driver); lp.NavigateOnSignInAccountButton();
		 * Thread.sleep(5000); // lp.ClickOnSignInBtn(); // Thread.sleep(5000);
		 * lp.EnterUserEmailAddress(); Thread.sleep(5000); lp.EnterUserPassword();
		 * Thread.sleep(5000); lp.ClickOnLogInBtn(); Thread.sleep(5000);
		 */

	}

}
