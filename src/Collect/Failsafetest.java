package Collect;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;

public class Failsafetest {
	public void hashmap() {
		Map<Integer, String> map =new ConcurrentHashMap<Integer, String>();
		 map.put(101," AMB");
		 map.put(106," KFC");
		 map.put(104," Dominos");
		 map.put(103," Mc donalds");
		 map.put(101," Pizza Hut");
		 
		 for(Entry<Integer, String> entry:map.entrySet()) {
			 if(entry.getKey()==103) {
				 map.put(108, "Burger King");             // While iterating intrrupted the iteration to replace any element.
				 // map.remove(103);                      //  to get concurrentmodificationexception.   
			 }                                            // create object with ConcurrentHashMap() insted of usng HashMap. to handle the excepton.
		                                                  // us
			 System.out.println(entry);
		 }
			 System.out.println("**************");
			 
			 for(Entry<Integer, String> entry:map.entrySet()) {
				 System.out.println(entry);
			 }
		 }
		 
		 
	
public static void main(String[] args) {
	Failsafetest f=new Failsafetest();
	f.hashmap();
}
}
