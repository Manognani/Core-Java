package FileHandling;

import java.io.Serializable;

public class Customer implements Serializable {
 /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
 int cid;
String name;
long cardNum;
transient int cvv; // cant serialize.
static int pin;   // can't serialize.

public Customer(int cid, String name, long cardNum, int cvv) {
	super();
	this.cid = cid;
	this.name = name;
	this.cardNum = cardNum;
	this.cvv = cvv;
	this.pin = pin;
	
}
@Override
public String toString() {
	return "Customer [cid=" + cid + ", name=" + name + ", cardNum=" + cardNum + "]";
}


}
