package base;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseTest {

	public WebDriver driver;

	@BeforeClass
	// setup -start the browser
	public void SetUp() {
		ChromeOptions options = new ChromeOptions();

		options.addArguments("--disable-notifications");
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-extensions");
        options.addArguments("--start-maximized");

        // ---------- Disable autofill & password manager ----------
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("autofill.credit_card_enabled", false);

        options.setExperimentalOption("prefs", prefs);

        // ---------- Use fresh Chrome profile ----------
       // options.addArguments("user-data-dir=/tmp/selenium-profile");
		// WebDriverManager.chromedriver().browserVersion("143.0.7499.110").setup();
		// WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
	}

	// TearDown
	 @AfterClass
	public void TearDown() {

		if (driver != null) {
			driver.quit();
		}
	}
}
