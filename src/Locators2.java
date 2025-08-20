import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators2 {

	public static void main(String[] args) throws InterruptedException{
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\Users\\HP\\Documents\\chromedriver\\chromedriver-win64\\chromedriver.exe");  
	    WebDriver driver=new ChromeDriver();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	    driver.get("https://www.facebook.com/login/");
	    driver.findElement(By.id("email")).sendKeys("9248765117");
	    driver.findElement(By.name("pass")).sendKeys("92487651");
	    driver.findElement(By.name("login")).click();
	    System.out.println(driver.findElement(By.cssSelector("button.loginbutton")).getText());
	    Thread.sleep(2000);
	    System.out.println(driver.findElement(By.tagName("h2")).getText());
//	    Assert.assertEquals(driver.findElement(By.tagName("h2")).getText(),"Find Your Account");
		
	}

}
