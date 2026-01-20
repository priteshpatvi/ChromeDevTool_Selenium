import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;

public class CDPCommandsTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		ChromeDriver driver=new ChromeDriver();
		
		DevTools devTools= driver.getDevTools();
		
		devTools.createSession();
		
		Map<String, Object> deviceMetric= new HashMap<String, Object>();
		
		deviceMetric.put("width", 600);
		deviceMetric.put("height", 1000);
		deviceMetric.put("deviceScaleFactor", 50);
		deviceMetric.put("mobile", true);
		
		
		driver.executeCdpCommand("Emulation.setDeviceMetricsOverride", deviceMetric);
		
		driver.get("https://rahulshettyacademy.com/angularAppdemo/");
		driver.findElement(By.cssSelector(".navbar-toggler")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.linkText("Library")).click();
		
	}

}
