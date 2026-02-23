package Collect;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Stack;
import java.util.Vector;

public class ListTest {
	public void arraylisttest() {   // arraylist default range 10.
		// <>-generic
		//<E> - element type -use only objective data types means classes.
		// type-Integer,String,Double,Employee,Customer
		ArrayList<Integer> a1=new ArrayList<Integer>();
		                   a1.add(10); // add the vaues
		                   a1.add(20);
		                   a1.add(30);
		                   a1.add(40);
		                   a1.add(50);
		                   a1.add(3, 100);
		                   a1.remove(3);
		                   System.out.println(a1.get(3));
		                   for(int i=0;i<a1.size();i++) {
		                	   System.out.println(a1.get(i)); // 
		                   }
		                   System.out.println("========================");
		                   for(Integer val:a1) {
		                	   System.out.println(val);
		                   }
	}
		                   public void linkedlisttest() {
		                	   LinkedList<Integer> li=new LinkedList<Integer>();
		                	   li.add(10);
		                	   li.add(20);
		                	   li.add(30);
		                	   li.add(1, 25);
		                	   for(Integer i:li) {
		                		   System.out.println(i);
		                	   }
		                	   
		                   
		                   }
		                   public void vectortest() {
		                	   Vector<String> v=new Vector<String>();
		                	   v.add("Sai");
		                	   v.add("Manu");
		                	   v.add("Hello");
		                	   v.add("Hi");
		                	   v.add("sai");
		                	   v.add(3, "Happy");
		                	   v.remove(5);
		                	   for(String str:v) {
		                		   System.out.println(str);
		                	   }
		                   }
		                   public void stackTest() {
		                	   Stack<String> s=new Stack<String>();
		                	   s.push("Hi");
		                	   s.push("Hello");
		                	   s.push("How");
		                	   s.push("Are");
		                	   s.push("You");
		                	   s.pop();
		                	   s.pop();
		                	   System.out.println("pop elements ::"+s.peek());
		                	   
		                	   for(String str:s) {
		                		   System.out.println(str);
		                	   }
		                   }
		             
	public static void main(String[] args) {
		ListTest l=new ListTest();
		// l.arraylisttest();
		// l.linkedlisttest();
		// l.vectortest();
		   l.stackTest();
	}

}
// add method is used to add the elements and get method used to read the elements,it is asynchronized.
// update the elements menas replace the elements in already exsting index, moving farward remain all elements. drawback low performance
// remove the elements means remove the elements in already exsting index, moving back word reamin all elements. drawback low performaence
// default range 10.if incease range arraylist resize upto 50%.
// linkedlist default range 0, new node create for storing new elements. 
// in linkedlist adding/removing elemts no need to moving farward and backward.
// it is more peferable to add/remove elemnts, it is asynchronized.
// vector working smilarly arraylist, its slower than arralist.it is synchronized, default 10 incease double of the size.
// vector add/remove elemnets moving farward and backward reaming all elements.
// Stack 1st in last out, add elements by using push() methos, remove elemnts by using pop() method.
// we want to know which element remove by using peek() method,






