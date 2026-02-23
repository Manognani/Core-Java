package Feautures8;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.Set;

public class DateTimeAPITest {
	public static void main(String[] args) {
		Date date=new Date();
		System.out.println(date);        // before java8 features get date like this.
		
		SimpleDateFormat sdf=new SimpleDateFormat("MM-dd-yyyy");
		System.out.println(sdf.format(date));
		
		// After java8 features 
		LocalDate id=LocalDate.now();  // get date only
		System.out.println(id);
		
		LocalTime it=LocalTime.now();
		System.out.println(it);       // get time only.
		
		
		LocalDateTime idt=LocalDateTime.now();  // get time and date at a time
		System.out.println(idt);
		 
	Set<String>	zones=ZoneId.getAvailableZoneIds();       // get all avaliable zones.
	                zones.stream().forEach(System.out::println);
	                
	    LocalTime zonetime=LocalTime.now(ZoneId.of("Japan"));
	    System.out.println(zonetime);                        // 
	}

}
