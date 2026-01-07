package loginAndSignupActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseTest;
import commonActions.CommonActions;

public class HomePage extends BaseTest {

	WebDriver driver;
	WebDriverWait wait;
	CommonActions ca;

	// By WhereFromAddress = By.xpath("//input[@placeholder='Where from?']");
	// By WhereToAddress = By.xpath("//input[@placeholder='Where to?']");
	By TripType = By.xpath("//span[@class='inline-block truncate']");
	By OneWayTripType = By.xpath("//span[text()='One way']");
	By RoundTripTripType = By.xpath("//span[text()='Round trip']");
	By ClickOnGetStartedBtn = By.xpath("//button[contains (text(), 'Get started')]");
	By UnderstandBtn = By.xpath("//button[contains (text(),'I understand')]");

	// By AddGolfBag = By.xpath("//button[@class='w-4 h-4 inline-flex items-center
	// justify-center disabled:text-neutral-500']");

	public HomePage(WebDriver driver) {

		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.ca = new CommonActions(driver);
	}

	public void EnterWhereFromAddress() throws InterruptedException {
		WebElement addressInput = driver.findElement(By.xpath("//input[@placeholder='Where from?']"));
		//addressInput.sendKeys("11975");
		addressInput.sendKeys("92477 92526 Headworks Rd");
		Thread.sleep(5000); // small wait for suggestions

		addressInput.sendKeys(Keys.ARROW_DOWN);
		addressInput.sendKeys(Keys.ENTER);
	}

	public void EnterWhereToAddress() throws InterruptedException {
		WebElement ToaddressInput = driver.findElement(By.xpath("//input[@placeholder='Where to?']"));
		ToaddressInput.sendKeys("90477 Johnson Rd");  //("50320");
		Thread.sleep(5000); // small wait for suggestions

		ToaddressInput.sendKeys(Keys.ARROW_DOWN);
		ToaddressInput.sendKeys(Keys.ENTER);
	}

	public void ClickOnTripTypeAddress() {
		wait.until(ExpectedConditions.elementToBeClickable(TripType)).click();
		System.out.println("Select the trip type");
	}

	public void ClickOneWayTypeAddress() {
		wait.until(ExpectedConditions.elementToBeClickable(OneWayTripType)).click();
		System.out.println("Select the One Way trip type");
	}

	/*
	 * public void ClickRoundTripTripTypeAddress() {
	 * wait.until(ExpectedConditions.elementToBeClickable(RoundTripTripType)).click(
	 * ); System.out.println("Select the RounTrip trip type"); }
	 */

	public void ClickOnGetStartedButton() {
		wait.until(ExpectedConditions.elementToBeClickable(ClickOnGetStartedBtn)).click();
		System.out.println("Click On The Get Started Button");
	}

	public void ClickOnIUnderstandBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(UnderstandBtn)).click();
		System.out.println("Click On The I Understand Button");
	}

	public void Step1HomePage() throws InterruptedException {
		EnterWhereFromAddress();
		Thread.sleep(5000);
		EnterWhereToAddress();
		Thread.sleep(5000);
		ClickOnTripTypeAddress();
		Thread.sleep(5000);

		ClickOneWayTypeAddress();
		Thread.sleep(5000);
		// ClickRoundTripTripTypeAddress();
		// Thread.sleep(5000);

		ClickOnGetStartedButton();
		Thread.sleep(5000);
		ClickOnIUnderstandBtn();

	}
}
