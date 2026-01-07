package commonActions;

import java.time.Duration;
import java.util.NoSuchElementException;

//import org.jspecify.annotations.Nullable;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseTest;

public class CommonActions extends BaseTest {

	public WebDriver driver;
	WebDriverWait wait;

	public CommonActions(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	public String getTextFromLocation(By loc) {
		if (isElementPresent(loc)) {
			return driver.findElement(loc).getText();
		} else {
			return null;
		}
	}

	public boolean isElementPresent(By by) {
		try {
			wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(by));
			driver.findElement(by);
			return true;
		} catch (NoSuchElementException e) {
			return false;
		}
	}

	public void openUrlToApplication() {
		driver.navigate().to("https://www.app.staging.shipsticks.com/");
		System.out.println("Appication url is open");
	}

	public void ClickOnElement(By loc, String name) {
		// wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(loc));

		wait.until(ExpectedConditions.elementToBeClickable(loc));
		driver.findElement(loc).click();
		System.out.println("Clicked on:" + name);

	}

}
