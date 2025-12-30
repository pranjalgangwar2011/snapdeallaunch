package hooks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class hook {
	public static WebDriver driver=null;
	@Before
	public void beforscenario() throws InterruptedException
	{
		System.out.println("This is before scenario from hooks class");
		 driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(5000);
	}
	@After
	public void afterscenario()
	{
		System.out.println("This is after scenario from hooks class");
		driver.quit();
	}
}
