package TstGITJenkin.JeNGIT;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestTestng {
	WebDriver driver = null;
	@BeforeClass
	public void driverInitialization() {
		driver =new  ChromeDriver();
	}
	@Test
	public void urlLaunch() {
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		try {Thread.sleep(5000);}catch(Exception e) {}
		System.out.println(driver.getTitle());
	}
	@Test
	public void enterusername() {
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Rajesh");
	}
	@AfterClass
	public void end() {
		driver.close();
		driver.quit();
	}
}

