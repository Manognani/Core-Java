package Stringhandling;

public class Stringtest2 {
	public static void main(String[] args) {
		  
		
		
// Literal store in SCP, Object store in Heap memory.if object store in heap memeory inside object literal
// literal is there so that literal store in scp so when creating object the data store in both heap and scp memory.
// 	Before object store in SCP, the object will compare with .equals methods. If object was already there no need to create again
// SCP don't accept duplicates.	But in heap always create new object.it accept duplicates.
		String s1=new String("Java"); // one object in heap - one object in SCP.
		String s2="Teja";  // literal direct store in SCP, before checking already existing or not.
		String s3=new String("Java"); // object store in Heap & SCP, in SCP already is there won't create again.
		String s4="Teja";  // already exits no need to create in SCP
		String s5="Java";
		String s6=new String("Teja");
		String s7="Bharath";
		String s8="Teja";
		String s9=new String("Teja");
		// == compares the object reference(Address)
		
		System.out.println(s1==s2);
		System.out.println(s9==s3);
		System.out.println(s4==s6);
		System.out.println(s4==s5);
		System.out.println(s8==s1);
		
		System.out.println("***************");
		// .equals compare content, it doesn't care about addrees and memory location.
		System.out.println(s1.equals(s2));
		System.out.println(s1.equals(s3));
		System.out.println(s2.equals(s4));
		System.out.println(s6.equals(s9));
		
	}

}
