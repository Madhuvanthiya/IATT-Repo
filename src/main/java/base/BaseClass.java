package base;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {
	public static WebDriver driver;
	
	public static void launchBrowser(String url) {
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
	}
	public static void enterButton(WebElement el) {
		el.click();
	}
	public static void jsClick(WebElement el) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", el);
	}
	public static void enterValue(WebElement el, String value) {
		el.sendKeys(value);
	}
	public static void implicitwaitss(int sec) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(sec));
	}
	
	public static String verifyText(WebElement el) {
		String text = el.getText();
		return text;
	}

}
