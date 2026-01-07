package loginAndSignupActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SignupPage {
	
	WebDriver driver;
	WebDriverWait wait;
	
	By GetStartedBtn = By.xpath("//div[@class='text']//a[@class='button'][normalize-space()='Get Started']");
	By UserName = By.xpath("//input[@placeholder='Email or Phone']");
	By ContinueBtn = By.xpath("//p[contains (text(), 'Continue')]");
	By Password = By.xpath("//input[@placeholder='Password']");
	By ContinuSignupBtn = By.xpath("//p[contains (text (), 'Continue')]");
	By Verification_Code= By.xpath("//input[@placeholder='Verification Code']");
	
	public String Valid_Email = "sharadqa@yopmail.com";
	public String Valid_New_Passowrd = "Test@123";
	
	
	public SignupPage(WebDriver driver) {
		
		  this.driver=driver;
		  this.wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		}
		
		public void ClickOnGetStartedBtn() 
		{
			wait.until(ExpectedConditions.elementToBeClickable(GetStartedBtn)).click();
	        //driver.findElement(GetStartedBtn).click();
		}
		public void EnterUserName()
		{		
			wait.until(ExpectedConditions.visibilityOfElementLocated(UserName)).sendKeys(Valid_Email);
		}
		public void ClickOnContinueBtn()
		{
			//wait.until(ExpectedConditions.elementToBeClickable(ContinueBtn)).click();
			driver.findElement(ContinueBtn).click();
}
		public void EnterPassword()
		{
			wait.until(ExpectedConditions.visibilityOfElementLocated(Password)).sendKeys(Valid_New_Passowrd);
			
		}
		public void ContinueSignupBtn()
		{
			//wait.until(ExpectedConditions.elementToBeClickable(LoginBtn)).click();
			driver.findElement(ContinuSignupBtn).click();
		}
		
		public void EnterVerificationCode() {
			driver.findElement(Verification_Code).sendKeys();
		}
}
