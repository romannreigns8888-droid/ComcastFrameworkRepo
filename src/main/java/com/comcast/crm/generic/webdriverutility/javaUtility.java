package com.comcast.crm.generic.webdriverutility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class javaUtility {
	
//Method -1	
	public int getRandomNumber() {
		Random ranDom=new Random();
		int ranDomNumber = ranDom.nextInt(10000);
		return ranDomNumber;
     }
//Method -2
	//to get System Date //to capture current date
	  public String getSystemDateYYYYDDMM() {
		   Date dateobj=new Date();
		  
		  SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
		  String date = sdf.format(dateobj);
		  return date;
	  }
//Method -3   //to capture previous date ("-") to capture future date("+")
	  //to get start date and end date
	  public String getRequriedDateYYYYDDMM(int days) {
		  
		  SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd");
		  
		  Calendar cal=sim.getCalendar();
		  cal.add(Calendar.DAY_OF_MONTH, days);
		 String reqDate = sim.format(cal.getTime());
		 
	       return reqDate;
	    }
}