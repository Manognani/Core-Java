package Collect;

import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class QueueTest {
	
	public void queuetest() {              // by using queue to iterate the data. 
		
		Queue<Integer> q=new LinkedList<>(); // creating object for queue and linkelist.
		               q.add(12);            // data execute in order.      
		               q.add(14);
		               q.add(16);
		               q.add(18);
		               q.add(20);
		               
		               q.remove();
		               q.remove();
		           for( Integer i:q) {
		        	   System.out.println(i);
		           }
	}
		           
		           public void priorityqueuetest() {    // how the data store in memory based on that address and order data will be remove.
		        	   PriorityQueue<String> pq=new PriorityQueue<>();   // data execute not in order.
		        	                         pq.add("aa");
		        	                         pq.add("cc");
		        	                         pq.add("kk");
		        	                         pq.add("gg");
		        	                         pq.add("ll");
		        	                         pq.add("mm");
		        	                         pq.remove();
		        	                         pq.remove();
		        	                         for(String s:pq) {
		        	                        	 System.out.println(s);
		        	                         }
		        	   
		           }
		           
		               
	
public static void main(String[] args) {
	QueueTest q=new QueueTest();
	
	q.queuetest();
	q.priorityqueuetest();
}
}
