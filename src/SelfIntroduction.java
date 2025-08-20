import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SelfIntroduction {

	public static void main(String[] args) {
		// declaration and instantiation of objects/variables 
		//Chrome driver
	    //System.setProperty("webdriver.chrome.driver","C:\\Users\\HP\\Documents\\chromedriver\\chromedriver-win64\\chromedriver.exe");  
	    //WebDriver driver=new ChromeDriver();  
	    //gecko driver
		System.setProperty("webdriver.gecko.driver","C:\\Users\\HP\\Downloads\\geckodriver-v0.33.0-win64//geckodriver.exe");  
	    WebDriver driver=new FirefoxDriver(); 
		//Microsoft edge
		//System.setProperty("webdriver.edge.driver","C:\\Users\\HP\\Downloads\\edgedriver_win64//msedgeriver.exe");  
	    //WebDriver driver=new EdgeDriver(); 
		
		driver.get("https://www.javatpoint.com/");
	    driver.getTitle();
	    System.out.println(driver.getTitle());
	    System.out.println(driver.getCurrentUrl());
	    driver.close();
	      
	 
	}

}
