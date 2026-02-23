package Feautures8;

public class Employee implements HR,Teamlead {
	// Default and static interfaces in java8 features.
	
	// Daimond problem--backward compatability.
	@Override
	public String company() {
		return "Infosys";
	}
	
	
	
	
@Override
	public String role() {
		// TODO Auto-generated method stub
		return HR.super.role();
	}
@Override
public void attendence() {
	// TODO Auto-generated method stub
	HR.super.attendence();
}



public static void main(String[] args) {
	Employee e=new Employee();
	System.out.println(e.company());
	System.out.println(e.role());
	HR.location();
	Teamlead.location();
	
	
}


}
// Functional interface-- have one abstract method and mutiple static and default methods.
// Create class Employee and interfaces HR and Teamlead. both interfaces have same obstract method.in employee class ovverride the that abstarct 
// method.we have a confusion thata method ovverirde from the which interface this problem is "DIAMOND PROBLEM"
// role method in both the interfaces. so whenever add unimplemented methods we have a option to choose which role method was ovverride.
// why becz role methods are write in default methods.if write in abstract methods to get daimond problem. create default methods to OVERCOME daimond problem.
// if i want add Hr attendance abstract method in hr then ovveride in employee child class not in department child class.if add any featuer in chind class that feature
// disburd the all child classes. insted of creating abstract method creating default mehtods to overcome this issue means backward compatability.create default mehtods to that partical interface then ovveriede 
// that particular child class. 
// createing static classes in inteface the call those static void methods in child class.cant overrise 




