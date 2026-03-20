package com.ninza.hrm.api.generic.javaUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	private Random ran;
	private Date dateobj;
	public int getRandomNumber() {
		ran=new Random();
		int random=ran.nextInt(5000);
		return random;
	}
	
	
	public String getSystemDateyyyyMMdd() {
		dateobj= new Date();
		
		SimpleDateFormat sdf= new SimpleDateFormat("yyyy-MM-dd");
		String date=sdf.format(dateobj);
		return date;
	}
	
	public String getRequiredDateyyyyMMdd(int days) {
		dateobj= new Date();
		SimpleDateFormat sdf= new SimpleDateFormat("yyyy-MM-dd");
		String date=sdf.format(dateobj);
		Calendar cal=sdf.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH,days);
		String reqDate = sdf.format(cal.getTime());
		return reqDate;
	}
}
