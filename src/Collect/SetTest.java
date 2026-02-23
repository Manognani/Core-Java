package Collect;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetTest {
	public void hashset() {
		Set<Integer> set=new HashSet<Integer>();
		set.add(12);
		set.add(14);
		set.add(16);
		set.add(19);
		set.add(14);
		set.add(null);
		
		for(Integer i:set) {
			System.out.println(i);
		}
	}
	
	public void linkedhashset() {
		Set<Integer> set=new LinkedHashSet<Integer>();
		set.add(12);
		set.add(14);
		set.add(16);
		set.add(19);
		set.add(14);
		set.add(null);
		
		for(Integer i:set) {
			System.out.println(i);
		}
	}
	public void Treeset() {
		Set<Integer> set=new TreeSet<Integer>();
		set.add(12);
		set.add(14);
		set.add(16);
		set.add(19);
		set.add(14);
		 // set.add(null);
		
		for(Integer i:set) {
			System.out.println(i);
		}
	}
	public static void main(String[] args) {
		SetTest set=new SetTest();
		// set.hashset();
		// set.linkedhashset();
		 set.Treeset();
	}

}
//  hashset it override duplicate values it allows null value also.
// linked hashset flowws the order, it allows null value.
// treeset it allows override and it don't allows null values. get allows sorting.
