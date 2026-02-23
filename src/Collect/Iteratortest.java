package Collect;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Iteratortest {
	
	public void itertortest() {
		List<Integer> a1=new ArrayList<Integer>(); // creating list reference and arraylistobject --creating object
		a1.add(10);
		a1.add(20);
		a1.add(30);
		a1.add(40);
		Iterator<Integer> itr=a1.iterator();
		while(itr.hasNext()) {      // condition true/false  // hasnext() method check the elements are availabil or not.
			System.out.println(itr.next());   // next() execute the the elemnts.
		}
		
	}
	public static void main(String[] args) {
		Iteratortest it=new Iteratortest();
		it.itertortest();
	}

}
