package FileHandling;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Serializationtest {
	public static void main(String[] args) throws IOException {
		Customer c1=new Customer(101,"Raju",12345L,123);
		System.out.println(c1);
		FileOutputStream fos=new FileOutputStream("C:\\mn\\customer.txt");
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		                   oos.writeObject(c1);
		                   oos.close();
		                   fos.close();
		                   System.out.println("seriallization done......");
	}



}// legacy classes synchronized.
// convert object code into byte code -- serialization
// conver byte code into object code --- Deserialization.
