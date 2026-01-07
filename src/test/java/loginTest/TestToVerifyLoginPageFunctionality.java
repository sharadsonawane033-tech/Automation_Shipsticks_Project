package loginTest;

import org.testng.annotations.Test;

import base.BaseTest;
import commonActions.CommonActions;
import loginAndSignupActions.HomePage;
import loginAndSignupActions.LoginPage;

public class TestToVerifyLoginPageFunctionality extends BaseTest {

	LoginPage lp;
	CommonActions ca;
	HomePage hp;

	@Test(priority = 1)
	public void PrerequisiteFunctionality() {

		try {

			System.out.println("Test case Started");
			lp = new LoginPage(driver);
			driver.get("https://www.app.staging.shipsticks.com/");

		} catch (Exception e) {
			System.out.println("Exception" + e.getMessage());
			e.printStackTrace();
			throw e;

		}

	}

	@Test(priority = 2)

	public void UserSignInFlow() throws Exception {
		lp.NavigateOnSignInAccountButton();
		Thread.sleep(5000);
		lp.ClickOnSignInBtn();
		Thread.sleep(5000);
		lp.EnterUserEmailAddress();
		Thread.sleep(5000);
		lp.EnterUserPassword();
		Thread.sleep(5000);
		lp.ClickOnLogInBtn();
		Thread.sleep(5000);
		lp.ClickOnUserAccountName();
		Thread.sleep(5000);
		lp.ClickOnTheMyAccountText();
		lp.ClickOnUserShipmentName();

	}

}
