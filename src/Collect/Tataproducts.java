package Collect;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Tataproducts implements Comparable<Tataproducts> {
	int id;
	String name;
	double price; // Intializing the data using constuctor / setters and getters methods
	public Tataproducts(int id, String name, double price) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
	}
	@Override
	public int compareTo(Tataproducts o) {
		return this.id-o.id;  // here 3 properties are thre so compare with id.
		//return this.price;    //  compare with price
		//return this,name ;    // compare with name.
	}
	
		
	
	@Override
	public String toString() {
		return "Tataproducts [id=" + id + ", name=" + name + ", price=" + price + "]";  // execute mainmeromry address, using this to string to get exact properties.
	}
	public static void main(String[] args) {           // create multiple objects.
		Tataproducts t1=new Tataproducts(101,"TCS",12.5);
		Tataproducts t2=new Tataproducts(102,"Tarzan",52.5);
		Tataproducts t3=new Tataproducts(103,"TATA Salt",10.5);
		Tataproducts t4=new Tataproducts(104,"Titan",15.5);
		Tataproducts t5=new Tataproducts(105,"TATA Water",82.5);
	
	List<Tataproducts> list=new ArrayList<Tataproducts>(); // in generic give custom objective.
	                   list.add(t1);
	                   list.add(t2);
	                   list.add(t3);
	                   list.add(t4);
	                   list.add(t5);
	                   
	               Collections.sort(list);    // we get eeror for sorting bez sort is working with comparable interface for all data types/objects. compare interface have compareto method
	               for ( Tataproducts i:list) {    
                                              // for custom methods  data comparesion also manually implemets with comparable.
	            System.out.println(i);        // again get error bcz inteface have abstract methods we gave to override those compareTo method to compare the properties/data.. 
	            System.out.println("");      // override comparto method.
                                             // comparable at a time one data sorting.
}
	
	}
}
// this is comparing the our multiple custom properties.