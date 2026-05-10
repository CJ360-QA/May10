package base;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	
	public static WebDriver driver;
	public static Logger logger;
	public static Properties prop;
	
	
	@BeforeClass
	public void setup() {
		if(driver==null) {
			try {
				FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"\\test\\resources\\configProp\\config.properties");
				prop=new Properties();
				prop.load(fis);
			}catch (IOException e) {
				throw new RuntimeException("failed to get properties");
			}
			String browser=prop.getProperty("browser");
			
			if(browser.equalsIgnoreCase("chrome")) {
				WebDriverManager.chromedriver().setup();
				ChromeOptions opt=new ChromeOptions();
				opt.addArguments("--starts-maximized");
				opt.addArguments("--disable-notification");
				opt.addArguments("--incognito");
				opt.addArguments("--headless");
				driver=new ChromeDriver(opt);
			}else if(browser.equalsIgnoreCase("edge")) {
				driver=new EdgeDriver();
			}else if(browser.equalsIgnoreCase("ie")) {
				driver=new InternetExplorerDriver();
			}else {
				throw new RuntimeException("invalid browser:"+browser);
			}
			
			driver.get(prop.getProperty("url"));
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			Cookie coc=driver.manage().getCookieNamed("SessionId");
			
		}
	}
	
	
	@AfterClass
	public void tearDown() {
		if(driver!=null) {
			driver.quit();
		}
	}
	
	@DataProvider (name="dp", indices= {0,2,4,6,7,8})
	public Object [][] loginData(){
		Object data[][]= {
				{"username","password"},
				{"username","password"},
				{"username","password"},
				{"username","password"},
				{"username","password"},
				{"username","password"},
				{"username","password"},
				{"username","password"},
				{"username","password"}
		};
		return data;
	}
	
	
	
	public String captureScreen(String ss)throws IOException {
		String time=new SimpleDateFormat("dd.MM.yyyy.hh.mm.ss").format(new Date());
		
		TakesScreenshot ts=(TakesScreenshot)driver;	
		File src=ts.getScreenshotAs(OutputType.FILE);
		
		String fileDrop=System.getProperty("user.dir")+"\\screenshots\\"+ss+"time"+Math.random()+".png";
		File trg=new File(fileDrop);
		
		FileUtils.copyFile(src, trg);
		return (fileDrop);
	}
}
