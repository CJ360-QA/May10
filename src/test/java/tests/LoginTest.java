package tests;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.LoginPage;
import utils.RetryAnalyzer;

public class LoginTest extends BaseClass{

	
	
	@Test (priority=1, dataProvider="dp", groups= {"smoke", "sanity"}, expectedExceptions=IOException.class, timeOut=3000, alwaysRun=false, enabled=true, retryAnalyzer=RetryAnalyzer.class, invocationCount=2, description="login", successPercentage=90)
	public void t01() {

		List<WebElement> links=driver.findElements(By.tagName("a"));
		int dup=0;
		List<String> duplicate=new ArrayList<>();
		
		System.out.println(links.size());   //otal link size
		
		for(int i=0;i<links.size(); i++) {
			String txt=links.get(i).getText();
			String href=links.get(i).getAttribute("href");
			
			for(int j=i+1; j<links.size(); j++) {
				String href2=links.get(i).getAttribute("href");
				String txt2=links.get(i).getText();
				
				if(txt.equals(txt2)) {
					dup++;
				}
				if(i%2==0) {
					links.get(i).click();
				}
				
				if(txt.length()==4 || links.get(i).getText().contains("ind")) {
					links.get(i).click();
				}
				
				if(links.get(i).isDisplayed()) {
					System.out.println(txt);
				}
				if(links.get(i).isEnabled()) {
					System.out.println(txt);
				}
				if(links.get(i).isSelected()) {
					System.out.println(txt);
				}
				
			}
			
			
		}
		
		
		LoginPage lp=new LoginPage(driver);
		
		
		
		
	}
	
	
	@Test (dependsOnMethods="dp", dependsOnGroups= {"smoke","sanity"}, description="login", dataProvider="dp", priority=2, groups="smoke", expectedExceptions=IOException.class, timeOut=3000, enabled=false, retryAnalyzer=RetryAnalyzer.class, alwaysRun=false, successPercentage=90, invocationCount=2)
	public void t2() throws IOException {

		List<WebElement> links=driver.findElements(By.tagName("a"));
		
		int attempt=0;
		int retry=4;
		
		while(attempt<retry) {		
				try {
			
		for(int i=0; i<links.size(); i++) {
			String href=links.get(i).getAttribute("href");
			
			if(href.isEmpty() || href==null) {
				System.out.println("this link value is empty:"+href);
				continue;
	
			}
			
			URL linkUrl=new URL(href);
			HttpURLConnection conn=(HttpURLConnection) linkUrl.openConnection();
			//conn.getConnectTimeout(4000);
			conn.setConnectTimeout(5000);
			conn.setReadTimeout(5000);
			conn.connect();
			
			if(conn.getResponseCode()<400) {
				System.out.println("valid link:"+href+" with response msg:"+conn.getResponseMessage());
				
			}else {
				System.out.println("broken link:"+href+" with response code:"+conn.getResponseCode());
			}
		}
			break;
		}
				catch (StaleElementReferenceException e) {
			e.printStackTrace();
			attempt++;
		}
		}
		
	}
	
	
	
	@Test 
	public void t3() {
		WebElement el1=driver.findElement(By.xpath("//div[@id='txt']"));
		
		Select slt=new Select(el1);
		
		boolean fl=slt.isMultiple();
		
		List<WebElement> options=slt.getOptions();
		
		for(int i=0; i<options.size(); i++) {
			
			String txt=options.get(i).getText();
			
			if(txt.contains("ind") || txt.length()==4|| txt.endsWith("in")) {
			slt.selectByVisibleText(txt);
			
			slt.deSelectByContainsVisibleText(txt);
			
			}
			
			if(txt.contains("india")|| txt.length()==5 || txt.endsWith("app")) {
				slt.selectByVisibleText(txt);
			}
			
			if(!options.get(i).isDisplayed()) {
				System.out.println(txt);
			}
			if(!options.get(i).isSelected()) {
				System.out.println(txt);
			}else {
				slt.deselectByVisibleText(txt);
			}
			if(options.get(i).isEnabled()) {
				System.out.println(txt);
			}
			for(int j=i+1; j<options.size(); j++) {
				String txt2=options.get(i).getText();
				
				if(txt.equals(txt2)) {
					System.out.println("this is dup:"+txt);
				}
			}
		}
		
		List<WebElement> selOpt=slt.getAllSelectedOptions();
		WebElement el3=slt.getFirstSelectedOption();
	}
}
