package loginAndSignupActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import commonActions.CommonActions;

public class OrderConfirmationPage {

	WebDriver driver;
	WebDriverWait wait;
	CommonActions ca;

	By EditOrderLink = By.xpath("//*[contains (text(), 'Edit Order')]");
	By ClickOnSkipLink = By.xpath("//button[contains(text(), 'Skip the tour')]");

	public OrderConfirmationPage(WebDriver driver) {

		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.ca = new CommonActions(driver);
	}

	public void ClickOnTheUserEditOrderLink() {
		wait.until(ExpectedConditions.elementToBeClickable(ClickOnSkipLink)).click();
		System.out.println("Click on the user edit order link");
	}

	public void ClickOnTheSkipTourButton() {
		wait.until(ExpectedConditions.elementToBeClickable(EditOrderLink)).click();
		System.out.println("Click on the skip the tour button");
	}

}
