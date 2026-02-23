package Collect;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Map.Entry;

public class MapTest {
	
	public void hashmaptest() {
		// create object to Interface Map with hashmap class
		// key      value
		
		Map<String, String> map=new HashMap<String, String>();  // -------- Object
		
		                   map.put("BSH123GH", "Bharath");      //  add elemtnts using put().
		                   map.put("MNH123GH", "Manu");
		                   map.put("AUH123GH", "Anand");
		                   map.put("PYH123GH", "Kaasmika");
		                   map.put("REH123GH", "Sravanthi");
		                   map.put("MNH123GH", "Isha");
		                   map.put("MOH123GH", "Isha");
		                   map.put(null,"yaseen");              // alows one null entry.
		                 
		                   
		         for(Entry<String, String> entry:map.entrySet()) {
		                	   
		        	 System.out.println(entry);
		         }
	}
	
	public void linkedhashmap() {
		         
		        
		       Map<String, String> map=new LinkedHashMap<String, String>();  // -------- Object
		 		
                 map.put("BSH123GH", "Bharath");      //  add elemtnts using put().
                 map.put("MNH123GH", "Manu");
                 map.put("AUH123GH", "Anand");
                 map.put("PYH123GH", "Kaasmika");
                 map.put("REH123GH", "Sravanthi");
                 map.put("MNH123GH", "Isha");
                 map.put("MOH123GH", "Isha");
                 map.put(null,"yaseen");              // alows one null entry.
               
                 
       for(Entry<String, String> entry:map.entrySet()) {  // if you want to iterate and access both value and key pairs using entryset() method. 
              	   
      	 System.out.println(entry);
       }  
		         }
       public void Treemap() {
	         
	        
	       Map<String, String> map=new TreeMap<String, String>();  // -------- Object
	 		
             map.put("BSH123GH", "Bharath");      //  add elemtnts using put().
             map.put("MNH123GH", "Manu");
             map.put("AUH123GH", "Anand");
             map.put("PYH123GH", "Kaasmika");
             map.put("REH123GH", "Sravanthi");
             map.put("MNH123GH", "Isha");
             map.put("MOH123GH", "Isha");
              // map.put(null,"yaseen");              // alows one null entry.
              map.put("ABC123", null);               // Tree allows null value not allows null key.
             
   for(Entry<String, String> entry:map.entrySet()) {
          	   
  	 System.out.println(entry);
   } 
       }
   public void Hashtable() {
       
       
       Hashtable<String, Integer> ht=new Hashtable<String, Integer>();  // -------- Object
 		
         ht.put("BSH123GH", 101);      //  add elemtnts using put().
         ht.put("MNH123GH", 102);
         ht.put("AUH123GH", 103);
         ht.put("PYH123GH", 104);
         ht.put("REH123GH", 105);
         ht.put("MNH123GH", 106);
         ht.put("MOH123GH", 107);
          // map.put(null,"yaseen");              // alows one null entry.
           // ht.put("ABC123", null);               // Tree allows null value not allows null key.
         
for(Entry<String, Integer> entry:ht.entrySet()) {
	//System.out.println(entry.getKey()+" "+entry.getValue());
      	   
	 System.out.println(entry);
	}
   }
	public static void main(String[] args) {
		MapTest mt=new MapTest();
		// mt.hashmaptest();
		 //mt.linkedhashmap();
		  // mt.Treemap();
		mt.Hashtable();
	}

}
// using hapmap to store data. data not stored in order. if key Id doesn't dulpicate. if key is duplicate value is overrided.
// key value may be duplicate. Hashmap also alloes null key.
// LinkedHashMap using get data in order.it allows null key.
// Hashmap and listed hashmap key and value allows null.
// Treemap only allows null value not null key.
// treemap follows sorting -- order.
// hashtable don't allows null key and value.