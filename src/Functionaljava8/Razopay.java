package Functionaljava8;
@FunctionalInterface
public interface Razopay {
	
public abstract  String payment();






public static void main(String[] args) {
	Razopay r=new Razopay() {

		@Override
		public String payment() {
			return "Payment Success..";
		}
		
		
	};
	      String status=r.payment();
	      System.out.println(status);

System.out.println("========================");

 Razopay r1=() ->  "Payment Success..";
	
	
	

      String status1=r1.payment();
      System.out.println(status1);

}

}
// using functionalinteface to add unique feauture to this razopay interface with lamda expresions.
//in java have default functionalinterface for runnable and callable interfaces.in runnable ovveride run method for execute the thread. so using this functional interface 
// to add unique thread execution feature to this runnable interface.
//create custom iterface and create one abstract method then using functinalinterface to give implementation in this interface itself only without creating childclass.
//using anonums inner type to ovveride the payment method then apply lambda expressions.
// implement lamda expression in between method() and method body{} ->
//then remove new object and construcor,then remove return type and retun statment and method name.then remove access modifier.
// if we have parameters remove datatype and brackets.if dont have parameters no need to remove brackets.
//
