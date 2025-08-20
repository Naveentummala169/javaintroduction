import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		// implicit wait of 5 secs
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\HP\\Documents\\chromedriver\\chromedriver-win64\\chromedriver.exe");  
	    WebDriver driver=new ChromeDriver();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	    driver.get("https://www.facebook.com/login/");
	    driver.findElement(By.id("email")).sendKeys("9902723813");
	    driver.findElement(By.name("pass")).sendKeys("990272");
	    driver.findElement(By.name("login")).click();
//	    System.out.println(driver.findElement(By.cssSelector("button.loginbutton")).getText());
	    driver.findElement(By.linkText("Forgotten account?")).click();
	    Thread.sleep(1000);
//	    driver.findElement(By.xpath("//input[@type='email']")).sendKeys("Naveen");
//	    driver.findElement(By.cssSelector("input[type='password']")).sendKeys("Naveen@169");
//	    driver.findElement(By.xpath("//input[@type='password']")).clear();
//	    driver.findElement(By.cssSelector("._42ft _4jy0 _52e0 _4jy6 _4jy1 selected _51sy")).click();

	}

}
