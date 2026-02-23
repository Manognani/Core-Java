package Stringhandling;

public final class Employee {  // creating custom immutable class for only read the data not modifying
	private final int id;
	private final String name;          // Declaration of variables.
	private final String city;         // Intializing variables by using constuctor.
	
	public Employee(int id, String name, String city) {
		super();
		this.id = id;
		this.name = name;
		this.city = city;
		
	}

	public int getId() {       // By using getters to read the data.
		return id;
	}


	public String getName() {
		return name;
	}

	

	public String getCity() {
		return city;
	}
	public static void main(String[] args) {
		Employee e1=new Employee (101, "Nazeer", "Guntur");
		          // e1.id=201;  // final varibale re intialize
		System.out.println(e1.id+" "+e1.name+" "+e1.city);
	}

	// using final class to don't override. using final and private varibales.
	
	

}
