package advanced_Selenium;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class SystemDate {

	public static void main(String[] args) {
		
	Date d = new Date();
	SimpleDateFormat sim = new SimpleDateFormat("yyyy-MM-dd");
	sim.format(d);
	Calendar cal =sim.getCalendar();
	cal.add(Calendar.DAY_OF_MONTH,30);
	System.out.println(sim.format(cal.getTime()));
	}
}
