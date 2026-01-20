import java.util.Optional;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v135.network.Network;

public class NetworkSpeed {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver= new ChromeDriver();
	
		DevTools devTools=driver.getDevTools();
		devTools.createSession();
		
		devTools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty()));
		
		devTools.send(Network.emulateNetworkConditions(false, 3000	, 20000, 100000, Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));
		
		devTools.addListener(Network.loadingFailed(), loadingFailed ->
		{
			System.out.println(loadingFailed.getErrorText());
			System.out.println(loadingFailed.getTimestamp());
			
		});
		
		long starttime=System.currentTimeMillis();
		
		driver.get("http://google.com");
		driver.findElement(By.name("q")).sendKeys("netflix", Keys.ENTER);
		
		driver.findElements(By.cssSelector(".LC20lb")).get(0).click();
		 
	    String title=driver.findElement(By.cssSelector(".our-story-card-title")).getText();
	    System.out.println(title);
		
		
        //driver.get("https://rahulshettyacademy.com/angularAppdemo/");
		
		//driver.findElement(By.cssSelector("button[routerlink*='library']")).click();
		
		long endtime= System.currentTimeMillis();
		
		System.out.println(endtime-starttime);
		
	}
}
