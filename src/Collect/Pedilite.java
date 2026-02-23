package Collect;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
// comparable at a time one data only sorting.by using comparator to sorting the multiple data at a time.

public class Pedilite {
	Integer pid;
	String pname;
	Double price;
	public Pedilite(Integer pid, String pname, Double price) {
		super();
		this.pid = pid;
		this.pname = pname;
		this.price = price;
	}
	public static void main(String[] args) {
		Pedilite p1=new Pedilite(102, "fevicol", 10.5);
		Pedilite p2=new Pedilite(103, "m-seal", 5.5);
		Pedilite p3=new Pedilite(101, "fevikwik", 12.5);
		Pedilite p4=new Pedilite(104, "anabond", 40.5);
		
		List<Pedilite> list=Arrays.asList(p1,p2,p3,p4);
		// Collections.sort(list,new BasedOnName());
		// Collections.sort(list,new BasedOnPrice());
		 //  BaesdonId b=new BaesdonId();
		  Collections.sort(list,new BaesdonId());
		  
		  String Property="price";
		  String ordertype="ASC";
		  
		  if(Property.equals("pid")) {
			  Collections.sort(list,new BaesdonId());
			  
		  }else if(Property.equals("pname")) {
			  Collections.sort(list,new BasedOnName());
			  
		  }else if(Property.equals("price")) {
			  Collections.sort(list,new BasedOnPrice());
			  
		  }
		 if(ordertype.equals("DESC")) {
			 Collections.reverse(list);
		 }
		 for(Pedilite pedilite:list) {
			  System.out.println(pedilite);
		 }
		  
		  
	}
	@Override
	public String toString() {
		return "Pedilite [pid=" + pid + ", pname=" + pname + ", price=" + price + "]";
	}

}
// comparable using to sort natural class. to override comapreTo() method.
//comparator using to sort custom classes. to override compare() method.