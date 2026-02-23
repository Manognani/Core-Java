package Collect;

public class Student implements Cloneable {
	int id;
	String name;
	public static void main(String[] args) throws CloneNotSupportedException {
		Student s1=new Student();
		        s1.id=123;
		        s1.name="Ramesh";
		        System.out.println(s1.id+" "+s1.name);
		        
		        
		        Student s2=(Student) s1.clone();    // directly coping data get eeror. directly can't copying the data by using clone.using cast.
		         System.out.println(s2.id+" "+s2.name);                                   // Again getting exception cloneNotSupportedException so pass throws declaration.
		         System.out.println(s2.getClass());          // 
	}            

}
