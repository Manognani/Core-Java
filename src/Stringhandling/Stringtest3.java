package Stringhandling;

public class Stringtest3 {
public static void main(String[] args) { // String methods.
	String s="Teja IT";
	System.out.println(s.charAt(2));     // using charAt() method to get string index.
	System.out.println(s.compareTo(s));  // s compare to s get zero results.
	System.out.println(s.concat(" Your java stop")); // add the another data to exixting data.
	System.out.println(s.contains("ja")); // these char are avaliable or not. true.
	System.out.println(s.endsWith("IT")); // ends with IT or not 
	System.out.println(s.equals("Teja IT"));// checking equals or not
	System.out.println(s.equalsIgnoreCase("teja it")); // checking equal or not ignore the case upper or lower.
	System.out.println(s.hashCode());  // get data address.
	System.out.println(s.indent(2));   // with space to execute the data.
	// System.out.println(indexOf("a")); 
	System.out.println(s.isBlank());  // s variable blank or not
	System.out.println(s.isEmpty());  // s variable empty or not.
	System.out.println(s.length());   // lenght of the string.
	System.out.println(s.replace("T", "K")); // replace with new char.
	System.out.println(s.startsWith("Te")); // start with "Te" or not -- true
	char[] charArr=s.toCharArray();
	System.out.println(charArr);    // find charecters array.
	System.out.println(s.toLowerCase());
	System.out.println(s.toUpperCase());
	String s2="Your Job Stop";
	String[] strarr=s2.split(" ");
	for(String words:strarr) {
		System.out.println(words);  // sysytem is a class, out is , println is method of println class,always expect3 string valu.
	}
}
}
