package TutorialsNinja.register;


import static org.testng.Assert.assertTrue;

import java.time.Duration;
import java.util.Date;


import org.openqa.selenium.By;
import org.openqa.selenium.By.ByXPath;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_RF_001 {

	@Test
	public void verifyRegisterValidation() {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
		
		driver.findElement(By.linkText("My Account")).click();
		driver.findElement(By.linkText("Register")).click();
		
		driver.findElement(By.id("input-firstname")).sendKeys("Shariful");
		driver.findElement(By.id("input-lastname")).sendKeys("Hoque");
		driver.findElement(By.id("input-email")).sendKeys(generateNewEmail());
		driver.findElement(By.id("input-telephone")).sendKeys("Shariful");
		driver.findElement(By.id("input-password")).sendKeys("123456");
		driver.findElement(By.id("input-confirm")).sendKeys("123456");
		driver.findElement(By.name("agree")).click();
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		
		Assert.assertTrue(driver.findElement(By.linkText("Logout")).isDisplayed());
		String expectedResult = "Your Account Has Been Created!";
		
		Assert.assertEquals(driver.findElement(By.xpath("//div[@id='common-success']//h1")).getText(), expectedResult);
		
		//String actualProperDetailsone = "Your Account Has Been Created!";
		String actualProperDetailsone = "Congratulations! Your new account has been successfully created!";
		String actualProperDetailstwo = "You can now take advantage of member privileges to enhance your online shopping experience with us.";
		String actualProperDetailsthree = "If you have ANY questions about the operation of this online shop, please e-mail the store owner.";
		String actualProperDetailsfour = "contact us";
		
		String expectedProperDetails = driver.findElement(By.id("content")).getText();
		
		Assert.assertTrue(expectedProperDetails.contains(actualProperDetailsone));
		Assert.assertTrue(expectedProperDetails.contains(actualProperDetailstwo));
		Assert.assertTrue(expectedProperDetails.contains(actualProperDetailsthree));
		Assert.assertTrue(expectedProperDetails.contains(actualProperDetailsfour));
		
		//driver.findElement(By.xpath("//a[text()='Continue']")).click();
		
		//Assert.assertTrue(driver.findElement(By.linkText("Edit your account information")).isDisplayed());
		
		driver.findElement(By.xpath("//a[text()='Continue']")).click();
	    Assert.assertTrue(driver.findElement(By.linkText("Edit your account information")).isDisplayed());
	}
	
	public String generateNewEmail () {
		
		return new Date().toString().replaceAll("\\s","").replaceAll("\\:","")+"@gmail.com";
	}

}
