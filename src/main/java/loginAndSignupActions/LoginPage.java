package loginAndSignupActions;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import commonActions.CommonActions;
import net.bytebuddy.utility.RandomString;

public class LoginPage {

	WebDriver driver;
	WebDriverWait wait;

	CommonActions ca;

	By signInAccountButton = By.xpath("//span[contains (text(),  'Sign In')]");
	By ClickSignInButton = By.xpath("//a[contains (text(), 'Sign In')]");
	By EnterEmailAddress = By.xpath("//img[@class='mx-auto mb-6']//following::input[@name='email']");
	By EnterUserPassword = By.xpath("//input[@id='password']");
	By LoginButton = By.xpath("//button[contains (text(), 'Log In')]");
	By ClickUserAccountProfile = By.xpath("//span[contains (text(), 'Hi, QA')]");
	By ClickOnMyAccountTextName = By.xpath("//a[@id='headlessui-menu-item-_r_2b_']");
	By ClickOnShipmentsText = By.xpath("//a[@id='headlessui-menu-item-_r_2b_']");

	public String Valid_Email = "alohaqa32977@gmail.com";
	public String Valid_Password = "Aloha@123";

	public LoginPage(WebDriver driver) {

		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.ca = new CommonActions(driver);
	}

	public void NavigateOnSignInAccountButton() {
		wait.until(ExpectedConditions.elementToBeClickable(signInAccountButton)).click();
		System.out.println("Navigate On the SignIn button");
	}

	public void ClickOnSignInBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(ClickSignInButton)).click();
		System.out.println("Click on the SignIn button");
	}

	public void EnterUserEmailAddress() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(EnterEmailAddress)).sendKeys(Valid_Email);
		System.out.println("Enter The User Email Address in the Email Field");
	}

	public void EnterUserPassword() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(EnterUserPassword)).sendKeys(Valid_Password);
		System.out.println("Enter The User Password in the Pasword Field");
	}

	public void ClickOnLogInBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(LoginButton)).click();
		System.out.println("Click on the LogIn button");
	}

	public void ClickOnUserAccountName() {
		wait.until(ExpectedConditions.elementToBeClickable(ClickUserAccountProfile)).click();
		System.out.println("Click on the User Account Profile Text");
	}

	public void ClickOnTheMyAccountText() {
		driver.switchTo().frame("lo-cs-frame");
		wait.until(ExpectedConditions.elementToBeClickable(ClickOnMyAccountTextName)).click();
		System.out.println("Click on the My Account Text");
	}

	public void ClickOnUserShipmentName() {
		wait.until(ExpectedConditions.elementToBeClickable(ClickOnShipmentsText)).click();
		System.out.println("Click on the User Shipment Profile Text");
	}
	public void LoginFlowstep2() throws InterruptedException
	{
		NavigateOnSignInAccountButton();
		ClickOnSignInBtn();
		Thread.sleep(5000);
		EnterUserEmailAddress();
		Thread.sleep(5000);
		EnterUserPassword();
		Thread.sleep(5000);
		ClickOnLogInBtn();
		Thread.sleep(5000);
		ClickOnUserAccountName();
		Thread.sleep(5000);
		ClickOnTheMyAccountText();
		ClickOnUserShipmentName();
		
	}
}
