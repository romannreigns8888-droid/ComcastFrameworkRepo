package com.comcast.crm.generic.webdriverutility;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {

//Method 1
	//wait utility (implicit wait)
	           public void waitForPageToLoad(WebDriver driver)  {  //we should pass session ID which browser waiting condition should wait
               driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20)); //(so it will get to know for this browser i should wait 
     }
  //explicit Wait
	           public void waitForElementPresent(WebDriver driver , WebElement element) {  //(1st. which browser, 2nd. for which element)
	        	   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	        	   wait.until(ExpectedConditions.visibilityOf(element));
	         }
//Method 2  //Switch to window
	           public void switchToTabonURL(WebDriver driver , String partialURL) {
	        	  Set<String> set = driver.getWindowHandles();
	        	  Iterator<String> it= set.iterator();
	        	  
	        	  while(it.hasNext()) {
	        		  String windowID = it.next();
	        		  driver.switchTo().window(windowID);
	        		  
	        		@Nullable
					String actUrl = driver.getCurrentUrl();
	        		if(actUrl.contains(partialURL)) {
	        			break;
	        		}
	        	  }
	           }
	           public void switchToTabonTitle(WebDriver driver , String partialTitle) {
		        	  Set<String> set = driver.getWindowHandles();
		        	  Iterator<String> it= set.iterator();
		        	  
		        	  while(it.hasNext()) {
		        		  String windowID = it.next();
		        		  driver.switchTo().window(windowID);
		        		  
		        		@Nullable
						String actTitle = driver.getTitle();
		        		if(actTitle.contains(partialTitle)) {
		        			break;
		        		}
		        	  }
		           }
//Method 3
	        //Switch to frame  //used overloaded methods in framework
	           public void switchtoFrame(WebDriver driver , int index) {
	        	   driver.switchTo().frame(index);
	           }
	           public void switchtoFrame(WebDriver driver , String nameID) {
	        	   driver.switchTo().frame(nameID);
	           }
	           public void switchtoFrame(WebDriver driver , WebElement element) {
	        	   driver.switchTo().frame(element);
	           }
//Method 4
	        //Switch to alert
	           public void switchtoAlertAndAccept(WebDriver driver) {
	        	   driver.switchTo().alert().accept();
	           }
	           public void switchtoAlertAndCancel(WebDriver driver) {
	        	   driver.switchTo().alert().dismiss();
	           }
//Method 5
	       //Select Tag DrpDwn
	           public void select(WebElement element , String text) {
	        	   Select sel=new Select(element);
	        	   sel.selectByVisibleText(text);
	           }
	           
	           public void select(WebElement element , int index) {
	        	   Select sel=new Select(element);
	        	   sel.selectByIndex(index);
	           }
//Method 6
	      //Actions class (Move to Element and double Click)
	           public void mouseMoveOnElement(WebDriver driver , WebElement element)  {
	        	   Actions act=new Actions(driver);
	        	   act.moveToElement(element).perform();
	           }
	           public void doubleClick(WebDriver driver , WebElement element) {
	        	   Actions act=new Actions(driver);
	        	   act.doubleClick(element).perform();
	           }
	   }