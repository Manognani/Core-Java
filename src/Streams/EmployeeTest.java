package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import Collect.Employee;

public class EmployeeTest {
	int id;
	String name;
	String dept;
	long   salary;
	String city;
	
	public EmployeeTest(int id, String name, String dept, long salary, String city) {
		super();
		this.id = id;
		this.name = name;
		this.dept = dept;
		this.salary = salary;
		this.city = city;
	}

	@Override
	public String toString() {
		return "EmployeeTest [id=" + id + ", name=" + name + ", dept=" + dept + ", salary=" + salary + ", city=" + city
				+ "]";
	}

	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDept() {
		return dept;
	}

	public void setDept(String dept) {
		this.dept = dept;
	}

	public long getSalary() {
		return salary;
	}

	public void setSalary(long salary) {
		this.salary = salary;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public static void main(String[] args) {
		
		EmployeeTest e1=new EmployeeTest(101,"Raju","Java",50000,"Hyderabad");
		System.out.println(e1.id+" "+e1.name+" "+e1.dept+" "+e1.salary+" "+e1.city);
		EmployeeTest e2=new EmployeeTest(102,"Sanju","Aws",150000,"Chennai");
		System.out.println(e2.id+" "+e2.name+" "+e2.dept+" "+e2.salary+" "+e2.city);
		EmployeeTest e3=new EmployeeTest(103,"Nandu","Python",250000,"Banglore");
		System.out.println(e3.id+" "+e3.name+" "+e3.dept+" "+e3.salary+" "+e3.city);
		EmployeeTest e4=new EmployeeTest(104,"Kaasu","CRM",40000,"Mumbai");
		System.out.println(e4.id+" "+e4.name+" "+e4.dept+" "+e4.salary+" "+e4.city);
		EmployeeTest e5=new EmployeeTest(105,"Sahith","Devops",80000,"Pune");
		System.out.println(e5.id+" "+e5.name+" "+e5.dept+" "+e5.salary+" "+e5.city);
		EmployeeTest e6=new EmployeeTest(106,"Adhi","Test",70000,"Gujarath");
		System.out.println(e6.id+" "+e6.name+" "+e6.dept+" "+e6.salary+" "+e6.city);
		EmployeeTest e7=new EmployeeTest(107,"Isha","C",100000,"Gurgon");
		System.out.println(e7.id+" "+e7.name+" "+e7.dept+" "+e7.salary+" "+e7.city);
		EmployeeTest e8=new EmployeeTest(108,"Sri","C++",90000,"Kolkota");
		System.out.println(e8.id+" "+e8.name+" "+e8.dept+" "+e8.salary+" "+e8.city);
		
		
		
		        List<EmployeeTest> list=Arrays.asList(e1,e2,e3,e4,e5,e6,e7,e8);
		                           list.stream()
		                           .filter(e -> e.dept.length()==4)
		                           .map(e ->e1.city.equals(e6))
		                           .sorted()
		                           .limit(1)
		                           .skip(0)
		                           .forEach(e -> System.out.println(e));
		                           
		                  
		                 System.out.println("========================");
		                 
		                 list.stream().forEach(e->System.out.println(e));
		                 
		                 
		             System.out.println("================collect===============");  
		      	       
		      List<EmployeeTest> list1 =list.stream().filter(e -> e.salary >50000).collect(Collectors.toList());
		        	           System.out.println(list1);
		                           
		        	 System.out.println("=============Min===================");  
		        	 
		        	 long min=list.stream().mapToLong(e->e.salary).min().getAsLong();
		              System.out.println(min);
		              
		              System.out.println("=============max===================");
		              
		              long max=list.stream().mapToLong(e->e.salary).max().getAsLong();
		              System.out.println(max);
		              
		              
		              System.out.println("===========count==============");
					  
					  long count=list.stream().count();
					   System.out.println("count ::"+count);
						
						System.out.println("=====================sum===========");
						
					   long sum=list.stream().mapToLong(e->e.salary).sum();
						System.out.println(sum); 
						
						
						System.out.println("===========match operations");
						 
						 boolean anyMatch=list.stream().anyMatch(e->e.name=="Nandu");
							System.out.println(anyMatch);
							
						boolean allMatch=list.stream().allMatch(e->e.dept=="Aws");
							System.out.println(allMatch);
							
						boolean noneMatch=list.stream().noneMatch(e->e.salary!=0);
							System.out.println(noneMatch);
							
					System.out.println("=============find operations==========");
							
							Optional<EmployeeTest> findAny=list.stream().findAny();
							System.out.println(findAny.get());
							
							Optional<EmployeeTest> findfirst=list.stream().findFirst();
							System.out.println(findfirst.get());
							
							System.out.println("==============================2nd heighest salary max===============");
							
							long secongheightsalary =list.stream().map(e->e.salary) 
									                  .distinct()
									                 .sorted(Comparator.reverseOrder())// comparater have reverse method it return reverseorder.
									                  .skip(1)
									                  .findFirst().get();
							 System.out.println("Seconghsalary ::"+secongheightsalary);
							 
							 System.out.println("==============java department count==============");
							 
							 long count1=list.stream().filter(e->e.dept.equals("Java")).count();
							 System.out.println("java dept:: "+count1);
							 
							 System.out.println("==================dept count=================");
									               
		                          long deptcount=list.stream()
		                        		         .map(e->e.dept)
		                        		         .distinct()
		                        		         .count();
		                          System.out.println("dept count::"+deptcount);
	}


	}


		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	
	
	
	
	
	
	
	
	
	
	
	
	
	


