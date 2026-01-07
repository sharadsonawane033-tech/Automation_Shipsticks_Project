package loginAndSignupActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import commonActions.CommonActions;

public class ShippingPage {

	WebDriver driver;
	WebDriverWait wait;
	CommonActions ca;

	By ClickonPlusIcon = By.xpath("//button[@aria-label='Increase Golf Bags count']");
	By SelectShipDateRdBtn = By.xpath("//button[contains(text(),'Ship Date')]");
	By ClickOnCalenderDrp = By.xpath("//span[@class='icon-chevron-down flex-shrink-0 ml-auto w-6 h-6']");
	By ClickOnCalenderFwArrow = By.xpath("//span[@class='icon-arrow-right flex-shrink-0 w-5 h-5']");
	By ClickOnCalenderDate = By.xpath("//button[@class='rdp-button_reset rdp-button rdp-day']");
	By ClickOnServicelevel = By.xpath("//div[@class='flex justify-between items-center mt-[10px] md:mb-2']");
	By ClickOntheNextTravelerBtn = By.xpath("//span[contains (text(), 'Next: Traveler Details')]");
	By ClickOnNextPackageandProtectionBtn = By.xpath("//span[contains (text(), 'Next: Package and Protection')]");
	By EnterFirstNameInPayment = By.xpath("//input[@id='firstName']");
	By EnterLastNameInPayment = By.xpath("//input[@id='lastName']");
	By EnterCardNumber = By.xpath("//input[@id='cardNumber']");
	By CardExpirationDate = By.xpath("//input[@id='expirationDate']");
	By EnterCardCVC = By.xpath("//input[@id='cvc']");
	By EnterBillingZipCode = By.xpath("//input[@id='billingZipCode']");
	By ClickOnNextReviewBtn = By.xpath("//span[contains (text(), 'Next: Review Order')]");
	By ClickOnConfirmAndPayBtn = By.xpath("//button[contains (text(), 'Confirm and Pay')]");
	By OrderConfirmationText = By.xpath("//h1[contains (text(), 'Your Order is Complete.')]");

	// By ClickOnCountryDrp =
	// By.xpath("//input[@id='headlessui-combobox-input-_r_1q_']");
	// By SelectCountFromCountryDrp = By.xpath("//div[contains (text(), 'United
	// States')]");

	public ShippingPage(WebDriver driver) {

		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.ca = new CommonActions(driver);
	}

	public void ClickOnGolfBagPlus() {
		wait.until(ExpectedConditions.elementToBeClickable(ClickonPlusIcon)).click();
		System.out.println("Click On the plus icon of golf bag");
	}

	public void ClickOnShipDateRadioButton() {
		wait.until(ExpectedConditions.elementToBeClickable(ClickonPlusIcon)).click();
		System.out.println("Click On the shipdate radio button");
	}

	public void ClickOnTheCalenderDropdown() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Accept cookie popup
		try {
			WebElement acceptCookies = wait
					.until(ExpectedConditions.elementToBeClickable(By.id("onetrust-accept-btn-handler")));
			acceptCookies.click();
		} catch (Exception e) {
			System.out.println("Cookie popup not displayed");
		}
		// Now click calendar dropdown
		wait.until(ExpectedConditions.elementToBeClickable(ClickOnCalenderDrp)).click();
		System.out.println("Click On the calender dropdown");
	}

	public void ClickOnTheCalenderFwArrow() {
		wait.until(ExpectedConditions.elementToBeClickable(ClickOnCalenderFwArrow)).click();
		System.out.println("Click On the calender forword arrow ");
	}

	public void ClickOnTheDateInCalender() {
		wait.until(ExpectedConditions.elementToBeClickable(ClickOnCalenderDate)).click();
		System.out.println("Click On the date in the calender field ");
	}

	public void ClickOnTheServiceLevel() {
		wait.until(ExpectedConditions.elementToBeClickable(ClickOnServicelevel)).click();
		System.out.println("Click On the service level ");
	}

	public void ClickOnTheNextTravelerBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(ClickOntheNextTravelerBtn)).click();
		System.out.println("Click On the Next Traveler Button ");
	}

	public void ClickOnThePackageAndProtectionBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(ClickOnNextPackageandProtectionBtn)).click();
		System.out.println("Selected the country from country dropdown");
	}

	public void EnterFirstNameInCard() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(EnterFirstNameInPayment)).sendKeys("QA");
		System.out.println("Entered the User First Name In Payment Details Section");
	}

	public void EnterLastNameInCard() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(EnterLastNameInPayment)).sendKeys("TEST");
		System.out.println("Enter the User Last Name In Payment Details Section");
	}

	public void EnterCardNumberInPayment() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(EnterCardNumber)).sendKeys("4111111111111111");
		System.out.println("Enter the card Number In Payment Details Section");
	}

	public void EnteCardExpirationDateInPayment() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(CardExpirationDate)).sendKeys("03/30");
		System.out.println("Enter the card Expiration Date In Payment Details Section");
	}

	public void EnterCardCVCNumberInPayment() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(EnterCardCVC)).sendKeys("123");
		System.out.println("Enter the card CVC Number In Payment Details Section");
	}

	public void EnterBillingZipCodeInPayment() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(EnterBillingZipCode)).sendKeys("97411");
		System.out.println("Enter the billing zip code In Payment Details Section");
	}

	public void ClickOnReviewBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(ClickOnNextReviewBtn)).click();
		System.out.println("Click On the Next Review order Button ");
	}

	public void handleSaveCardPopup() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			driver.switchTo().activeElement().sendKeys(Keys.ESCAPE);

			System.out.println("Popup closed using ESC key");

		} catch (Exception e) {
			System.out.println("Popup not present");
		}
	}

	public void ClickOnConfirmBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(ClickOnConfirmAndPayBtn)).click();
		System.out.println("Click On the confirm and Pay Button ");
	}

	public void VerifyOrderConfirmationText() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(OrderConfirmationText));
		Assert.assertTrue(driver.findElement(OrderConfirmationText).isDisplayed(),
				"Order confirmation text is NOT displayed");
		System.out.println("User is on order confirmation page");
	}

	public void ShipmentBookingPageFuctionalityFlowStep3() throws InterruptedException {
		ClickOnGolfBagPlus();
		Thread.sleep(5000);
		ClickOnShipDateRadioButton();
		Thread.sleep(5000);
		ClickOnTheCalenderDropdown();
		Thread.sleep(5000);
		ClickOnTheCalenderFwArrow();
		Thread.sleep(5000);
		ClickOnTheDateInCalender();
		Thread.sleep(5000);
		ClickOnTheServiceLevel();
		Thread.sleep(5000);
		ClickOnTheNextTravelerBtn();
		Thread.sleep(5000);
		ClickOnThePackageAndProtectionBtn();
		Thread.sleep(5000);
		EnterFirstNameInCard();
		Thread.sleep(10000);
		EnterLastNameInCard();
		Thread.sleep(5000);
		EnterCardNumberInPayment();
		Thread.sleep(5000);
		EnteCardExpirationDateInPayment();
		Thread.sleep(5000);
		EnterCardCVCNumberInPayment();
		Thread.sleep(5000);
		EnterBillingZipCodeInPayment();
		Thread.sleep(5000);
		ClickOnReviewBtn();
		Thread.sleep(5000);
		ClickOnConfirmBtn();
		Thread.sleep(5000);
		VerifyOrderConfirmationText();
		Thread.sleep(5000);

	}

}

/*
 * public void VerfyOrderIsCompleted(){
 * wait.until(ExpectedConditions.elementToBeClickable(OrderConfirmationText));
 * System.out.println("Click On the confirm and Pay Button ");
 * Assert.assertTrue(printLabelsBtn.isDisplayed(),
 * "Print Labels button is NOT visible" );
 */

/*
 * public void ClickOnTheCountryDrp() {
 * wait.until(ExpectedConditions.elementToBeClickable(ClickOnCountryDrp)).click(
 * ); System.out.println("Click on country drp and select country"); } public
 * void ClickOnTheCountryName() {
 * wait.until(ExpectedConditions.elementToBeClickable(SelectCountFromCountryDrp)
 * ).click(); System.out.println("Selected the country from country dropdown");
 * }
 */