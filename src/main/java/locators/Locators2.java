package locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Locators2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\gunji\\OneDrive\\Desktop\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		String password = getPassword(driver);
		System.out.println(password);
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.id("inputUsername")).sendKeys("Bhanu");

		driver.findElement(By.name("inputPassword")).sendKeys(password);

		driver.findElement(By.className("submit")).click();

		Thread.sleep(2000);

		System.out.println(driver.findElement(By.xpath("//p")).getText());
		Thread.sleep(1000);
		Assert.assertEquals(driver.findElement(By.xpath("//p")).getText(), "You are successfully logged in.");

		// xpath using class attribute. this is one way
		// driver.findElement(By.xpath("//button[contains(@class,'logout-btn')]")).click();

		// xpath using attribute . this is 2nd way
		driver.findElement(By.xpath("//button[contains(text(),'Log Out')]")).click();

		driver.close();

	}

	public static String getPassword(WebDriver driver) throws InterruptedException {

		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("button.reset-pwd-btn")).click();
		Thread.sleep(2000);
		String passwordText = driver.findElement(By.cssSelector("form p")).getText(); // Please use temporary password
																						// 'rahulshettyacademy' to
																						// Login.

		String passArr[] = passwordText.split("'");
		// 0 - Please use temporary password
		// 1 - rahulshettyacademy' to Login.

		String password = passArr[1].split("'")[0];
		// 0 - rahulshettyacademy
		// 1- to Login.

		// String password = passArr2[0];

		return password;

	}

}
