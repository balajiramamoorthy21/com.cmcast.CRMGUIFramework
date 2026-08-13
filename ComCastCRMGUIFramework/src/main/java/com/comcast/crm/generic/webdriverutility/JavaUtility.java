package com.comcast.crm.generic.webdriverutility;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.Random;

public class JavaUtility {
	public int getRandomNumber()
	{
		Random ranDom=new Random();
		int ranDomNumber = ranDom.nextInt(5000);
		return ranDomNumber;	
	}
	public String getSyestemdateYYYDDMM() {
		Date dateObj= new Date(0);
		
		SimpleDateFormat sdf= new SimpleDateFormat("YYYY-MM-DD");
		String date = sdf.format(dateObj);
		return date;
		
		
	}

}
