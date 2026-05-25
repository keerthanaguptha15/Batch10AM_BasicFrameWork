package JSExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class JSExecutorClass1 {
  @Test
  public void xpath() throws InterruptedException {
	  System.setProperty("webDriver.chrome.driver","‪C:\\Users\\Keert\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		 
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  Thread.sleep(3000);
	  driver.get("https://www.amazon.in/?tag=msndeskabkin-21&ref=pd_sl_8g2yck1fbx_e&adgrpid=1316117075550739&hvadid=82257643759350&hvnetw=o&hvqmt=e&hvbmt=be&hvdev=c&hvlocint=&hvlocphy=149648&hvtargid=kwd-82258246510655:loc-90&hydadcr=14451_2459079&mcid=94da0048b1513895b9dcc63223dbf030");;
	  Thread.sleep(6000);

	  driver.findElement(By.linkText("Fulfilment by Amazon")).click();
	   	
  }
}
