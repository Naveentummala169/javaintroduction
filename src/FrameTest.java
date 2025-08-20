
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
public class FrameTest {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		//System.setProperty("webdriver.chrome.driver", "C:\\Users\\HP\\Downloads\\chromedriver\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/droppable/");
//		System.out.println(driver.findElement(By.tagName("iframe")).getSize());
//		driver.switchTo().frame(0);
		driver.switchTo().frame(driver.findElement(By.cssSelector("iframe[class='demo-frame']")));
		driver.findElement(By.id("draggable")).click();	
		Actions a = new Actions(driver);
		WebElement source = driver.findElement(By.id("draggable"));
		WebElement target = driver.findElement(By.id("droppable"));
		a.dragAndDrop(source, target).build().perform();
		driver.switchTo().defaultContent();
		
//		driver.get("https://jqueryui.com/droppable/#accepted-elements");
//		driver.switchTo().frame(driver.findElement(By.cssSelector("iframe[class='demo-frame']")));
//		driver.findElement(By.id("draggable-nonvalid")).click();
//		Actions a = new Actions(driver);
//		WebElement source = driver.findElement(By.id("draggable-nonvalid"));
//		WebElement source = driver.findElement(By.id("draggable"));
//		WebElement target = driver.findElement(By.id("droppable"));
//		a.dragAndDrop(source, target).build().perform();
		
//		driver.close();
		
		
		
		
		
		
		
		
		
		
		
//		driver.get("https://www.selenium.dev/selenium/docs/api/java/index.html?overview-summary.html");	
//		driver.switchTo().frame("packageListFrame");
//		driver.findElement(By.xpath("//a[normalize-space()='org.openqa.selenium']")).click();
//		driver.switchTo().defaultContent();
//		Thread.sleep(3000);
//		driver.switchTo().frame("packageFrame");
//		driver.findElement(By.xpath("//a[normalize-space()='Alert']")).click();
//		driver.switchTo().defaultContent();
//		Thread.sleep(3000);
//		driver.switchTo().frame("classFrame");
//		driver.findElement(By.xpath("//a[normalize-space()='Help']")).click();
//		driver.switchTo().defaultContent();
		
		
	}

}
