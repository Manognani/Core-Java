package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import Collect.Employee;

public class CollectorsTest {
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
		
		//=========================tolist========================collectors 
		
		  List<EmployeeTest> list=Arrays.asList(e1,e2,e3,e4,e5,e6,e7,e8);
		  
		                     List<EmployeeTest> JavaEmpList = list.stream()
		                      .filter(e->e.dept.equalsIgnoreCase("Java"))
		                      .collect(Collectors.toList());
		                      System.out.println(JavaEmpList);
		                      
	 //==============================toset===========================
		               Set<String> deptset= list.stream()
		                      .map(e->e.dept) // .map(EmployeeTest::dept)
		                      .distinct()
		                      .collect(Collectors.toSet());
		               System.out.println(deptset);
	//============================toMap=====================================	
		     Map<Integer, String> map=list.stream()
		                     // .collect(Collectors.toMap(e->e.getId(), e->e.getName()));
		                       .collect(Collectors.toMap(EmployeeTest::getId, EmployeeTest::getName));
		                          System.out.println(map);
		      //tomap to map employee id with employee name .                    
		                          
		     Map<Integer, EmployeeTest> empmap= list.stream()
		                          .collect(Collectors.toMap(EmployeeTest::getId, Function.identity()));
		                               System.out.println(empmap);
		                               
		                map.entrySet().stream().forEach(System.out::println);               
		                               
		     //using Map to in key=id then value= employee data. for that using function.identity.  
		                               
//====================================tocollection==============================================
		   LinkedList<EmployeeTest> linkedlist= list.stream()
		                  ///.collect(Collectors.toCollection(()-> new LinkedList<EmployeeTest>()));
		                  .collect(Collectors.toCollection(LinkedList::new));
		                System.out.println(linkedlist);
		     // using tocollections to convert one formof list into another form of list like arrylist into linkedlist.           
		                
//=================================	tojoining=======================================================
		             String joinnames= list.stream()
		                .map(EmployeeTest::getName)
		                .collect(Collectors.joining("|"));
		                System.out.println(joinnames);
		                
		    //Raju|Sanju|Nandu|Kaasu|Sahith|Adhi|Isha|Sri like this join the names.
		                
//====================================counting==============================================
		                long count =list.stream()
		                		.filter(e->e.getDept().equalsIgnoreCase("Java"))
		                		.collect(Collectors.counting());
		                		System.out.println(count);
		                		
//=====================================collectionAndThen=======================================
		    LinkedHashMap<Integer, EmployeeTest>linkedHashMap=list.stream()
		                		.collect(Collectors.collectingAndThen
		                				(Collectors.toMap(EmployeeTest::getId, Function.identity()),LinkedHashMap::new)); 
		                            System.out.println(linkedHashMap);
		                            
		      //  LinkedList<EmployeeTest>  list2=list.stream()
		        		               //  .map(EmployeeTest::getCity)
		        		          //.collect(Collectors.collectingAndThen
		        				//(Collectors .toList(),LinkedList::new));
            // list convert into map then again convert into linkedHashMap.
		                            
		                            
		                 
		      //===============================MaxBy&MinBy==========================================
		                          Optional<Long> max= list.stream()
		                            .map(EmployeeTest::getSalary)
                                    .collect(Collectors.maxBy(Comparator.naturalOrder()));
		                            System.out.println(max);
		                            
		                            Optional<Long> min= list.stream()
				                            .map(EmployeeTest::getSalary)
		                                    .collect(Collectors.minBy(Comparator.naturalOrder()));
				                            System.out.println(min); 
				                            
//=======================================summingint,summinglong,summingdouble==============================
				                          
				       double sum = list.stream()
				             .map(EmployeeTest::getSalary)
				             .collect(Collectors.summingDouble(e->e));
				       System.out.println(sum);
		                            
		                
//======================================averagingint,averaginglong,averagingdouble============
				       double avg=list.stream()
				    		   .map(EmployeeTest::getSalary)
				    		   .collect(Collectors.averagingLong(e->e));
				       System.out.println(avg);
				       
//================================summerizing===================================================
				       DoubleSummaryStatistics dss=list.stream()
				    		   .map(EmployeeTest::getSalary)
				    		   .collect(Collectors.summarizingDouble(e->e));
				       System.out.println("min  ::"+dss.getMin());
				       System.out.println("max  ::"+dss.getMax());
				       System.out.println("count  ::"+dss.getCount());
				       System.out.println("avg  ::"+dss.getAverage());
				       System.out.println("sum  ::"+dss.getSum());
				      
//=================================grouping By======================================================
				       
				                 Map<String,List<EmployeeTest>> depMap= list.stream()
				                    .collect(Collectors.groupingBy(EmployeeTest::getDept));
				                  System.out.println(depMap);
				       
				                  
//=====================================partitioning by===============================================
				                  
		 Map<Boolean, List<EmployeeTest>>  partitioningby= list.stream()
				                                   .collect(Collectors.partitioningBy(e->e.getSalary()>50000));
		                                         System.out.println(partitioningby);
		                                         
		                                        Map<String, Long>deptcount=list.stream()
		                                                .collect(Collectors.groupingBy(EmployeeTest::getDept,Collectors.counting()));	
		                                        System.out.println(deptcount);
		                                        
		                                    Map<String, Double> deptavg=list.stream()
		                                     .collect(Collectors.groupingBy(
		                                    		 EmployeeTest::getDept,Collectors.averagingDouble(EmployeeTest::getSalary)));
		                                     System.out.println(deptavg);
		                                     
				       
				       
	//======================================================================================
		               //   HashMap<Integer, EmployeeTest>HashMap=list.stream()   // iterate the string.
		             		                	//	.collect(Collectors.collectingAndThen
		             		                			//	(Collectors.toMap(EmployeeTest::getId, Function.identity()),HashMap::new))
		             		                	//	.forEach(EmployeeTest map.entrySet());
		           
		             		                           // System.out.println(HashMap);
		         //=========================================================================================  
		             		                            
		                    long secongheightsalary =list.stream().map(e->e.salary) 
						                  .distinct()
						                 .sorted(Comparator.reverseOrder())
						                  .skip(1)
						                  .findFirst().get();
				 System.out.println("Seconghsalary ::"+secongheightsalary);
				 
		             		                            
				     
				       
				       
				       
				       
				       
				       
				       
		                          
		                      
		                         
		                      
		                      
	
		               
		                      
          
	}

}
