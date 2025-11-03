
package com.suitecrm.crm.webdriverutility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {

	public int getRandomNumber() {
		Random random = new Random();
		int randomNumber = random.nextInt(3000);
		return randomNumber;
	}

	public String getSystemDate() {
		Date dateObj = new Date();//new Date() → current date & time create pannum (system date & time)
		SimpleDateFormat sdf = new SimpleDateFormat("MM-dd-yyyy");
		String date = sdf.format(dateObj);
		return date;
	}

	public String getRequiredDate(int days) {

		SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
		Calendar cal = Calendar.getInstance();//current date & time object create pannum
		cal.add(Calendar.DAY_OF_MONTH, days);//cal.add() → current date ku days add pannum If days = 5 → today + 5 days
		String requireddate = sdf.format(cal.getTime());//cal.getTime() → Calendar object → Date object convert pannum
		return requireddate;

	}

}
