import java.util.Optional;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v135.network.Network;
import org.openqa.selenium.devtools.v136.network.model.Request;
import org.openqa.selenium.devtools.v136.network.model.Response;

public class NetworkLogActivity {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver= new ChromeDriver();
		
		DevTools devTools= driver.getDevTools();

		devTools.createSession();
		devTools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty()));
		
		devTools.addListener(Network.requestWillBeSent(), request ->
			
		{
			org.openqa.selenium.devtools.v135.network.model.Request req=request.getRequest();
		}
				);
		
		devTools.addListener(Network.responseReceived(), response ->
		
		{
		org.openqa.selenium.devtools.v135.network.model.Response res= response.getResponse();
		
		if(res.getStatus().toString().startsWith("4")) {
			System.out.println(res.getUrl()+ "is failing with status code"+res.getStatus());
			
		}
		
		}
		
	);
		
		
	}

}
