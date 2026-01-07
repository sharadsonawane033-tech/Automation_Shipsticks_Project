package loginTest;

import org.testng.annotations.Test;

import base.BaseTest;
import commonActions.CommonActions;
import loginAndSignupActions.HomePage;
import loginAndSignupActions.LoginPage;
import loginAndSignupActions.ShippingPage;

public class TestToVerifyShippingFunctioality extends BaseTest {

	HomePage hp;
	LoginPage lp;
	CommonActions ca;
	ShippingPage sp;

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
	public void CreateShipment() throws InterruptedException {

		HomePage hp = new HomePage(driver);
		hp.Step1HomePage();

		LoginPage lp = new LoginPage(driver);
		lp.NavigateOnSignInAccountButton();
		Thread.sleep(10000);
		/*
		 * lp.ClickOnSignInBtn(); Thread.sleep(5000);
		 */
		lp.EnterUserEmailAddress();
		Thread.sleep(5000);
		lp.EnterUserPassword();
		Thread.sleep(5000);
		lp.ClickOnLogInBtn();
		Thread.sleep(5000);
	}

	@Test (priority=3)
	public void VerifyOrderCompletion() throws InterruptedException {

		ShippingPage sp = new ShippingPage(driver);

		sp.ClickOnGolfBagPlus();
		Thread.sleep(5000);
		sp.ClickOnShipDateRadioButton();
		Thread.sleep(2000);
		sp.ClickOnTheCalenderDropdown();
		Thread.sleep(2000);
		sp.ClickOnTheCalenderFwArrow();
		Thread.sleep(2000);
		sp.ClickOnTheDateInCalender();
		Thread.sleep(5000);
		sp.ClickOnTheServiceLevel();
		Thread.sleep(5000);
		sp.ClickOnTheNextTravelerBtn();
		Thread.sleep(5000);
		sp.ClickOnThePackageAndProtectionBtn();
		Thread.sleep(5000);
		sp.EnterFirstNameInCard();
		Thread.sleep(10000);
		sp.EnterLastNameInCard();
		Thread.sleep(10000);
		sp.EnterCardNumberInPayment();
		Thread.sleep(10000);
		sp.EnteCardExpirationDateInPayment();
		Thread.sleep(10000);
		sp.EnterCardCVCNumberInPayment();
		Thread.sleep(5000);
		sp.EnterBillingZipCodeInPayment();
		Thread.sleep(5000);
		sp.ClickOnReviewBtn();
		Thread.sleep(5000);
		// sp.handleSaveCardPopup();
		// Thread.sleep(5000);
		sp.ClickOnConfirmBtn();
		Thread.sleep(5000);
		// sp.handleSaveCardPopup();
		// Thread.sleep(5000);
		sp.VerifyOrderConfirmationText();
		Thread.sleep(5000);

		/*
		 * sp.ClickOnTheCountryDrp(); Thread.sleep(5000); sp.ClickOnTheCountryName();
		 * Thread.sleep(5000);
		 */

	}
	
	
}

/*
 * hp.EnterWhereFromAddress(); Thread.sleep(5000); hp.EnterWhereToAddress();
 * Thread.sleep(5000); hp.ClickOnTripTypeAddress(); Thread.sleep(5000);
 * hp.ClickOneWayTypeAddress(); Thread.sleep(5000);
 * hp.ClickOnGetStartedButton(); Thread.sleep(3000);
 * System.out.println("Current URL: " + driver.getCurrentUrl());
 */
