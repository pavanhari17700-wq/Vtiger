package utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

/**
 * @author pavan
 * This is a reusable class, it returns a random number, Today's date and date after given period
 */
public class JavaUtility {
	
	/**
	 * This is a reusable method to return the random integer value 
	 *  
	 * @return
	 */
	public int fetchRandomInteger() {
		Random r = new Random();
		return r.nextInt(1, 1000);
	}
	
	
	/**
	 * 
	 * @return
	 */
	public  String fetchcurrentDate() {
		Date  dobj = new Date();
		SimpleDateFormat sim = new SimpleDateFormat("yyyy-MM-dd");
		String CurrentDate = sim.format(dobj);
		return CurrentDate;
		
	}
	
	
	public void fetchDateAfterGivenDays(int days) {
		Date dobj = new Date();
		SimpleDateFormat sim = new SimpleDateFormat("yyyy-MM-dd");
		

	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
