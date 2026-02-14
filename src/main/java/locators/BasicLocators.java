package locators;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasicLocators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
 System.setProperty("webdriver.chrome.driver", "C:\\Users\\gunji\\OneDrive\\Desktop\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
 WebDriver driver = new ChromeDriver();
 driver.manage().window().maximize();
 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

 
 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
 driver.get("https://rahulshettyacademy.com/locatorspractice/");
 driver.findElement(By.id("inputUsername")).sendKeys("Bhanu");

 driver.findElement(By.name("inputPassword")).sendKeys("bhanu@123gmail.com");
 Thread.sleep(1000);
 driver.findElement(By.className("submit")).click();
 
WebElement  Errormsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("p.error")));
System.out.println(Errormsg.getText());

driver.findElement(By.linkText("Forgot your password?")).click();

driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Bhanu");
driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("rahulshetty@gmail.com");
Thread.sleep(1000);
driver.findElement(By.xpath("//input[@type='text'][2]")).clear();
driver.findElement(By.cssSelector("input[type='text']:nth-child(3)")).sendKeys("bhanu@gmail.com");
//Thread.sleep(1000);
driver.findElement(By.xpath("//form/input[3]")).sendKeys("8639887965");
//click on reset button
driver.findElement(By.cssSelector("button.reset-pwd-btn")).click();

System.out.println(driver.findElement(By.cssSelector("form p")).getText());
driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]")).click();
//back to again login 
driver.findElement(By.cssSelector("input[placeholder='Username']")).sendKeys("Puja");
driver.findElement(By.cssSelector("input[placeholder='Password']")).sendKeys("rahulshettyacademy");

Thread.sleep(1000);

driver.findElement(By.xpath("(//input[@type='checkbox'])[1]")).click();
driver.findElement(By.xpath("(//input[@type='checkbox'])[2]")).click();

//driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click();
driver.findElement(By.cssSelector("button.submit.signInBtn")).click();

driver.close();

 

	}

}
