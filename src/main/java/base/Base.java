package base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import utils.ConfigReader;
public class Base {
	public static WebDriver driver;
	public void launchBrowser() throws InterruptedException{
		driver=new ChromeDriver();
		Thread.sleep(3000);
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.get(ConfigReader.getProperty("url"));
		Thread.sleep(3000);
		}
	}
