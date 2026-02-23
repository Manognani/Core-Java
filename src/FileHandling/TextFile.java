package FileHandling;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class TextFile {
	public static void main(String[] args) throws IOException {
		File file=new File("C:\\mn\\test.txt");            // create file 
		FileWriter fw=new FileWriter(file);                           // using FileWriter to write data and file reference pass through in FileWriter.
	
		BufferedWriter bw=new BufferedWriter(fw);  // buetification , data in one by one line.
		// here we can pass file path location -to write the content
		bw.write("Teja IT");
		bw.newLine();                // using this to data save in new line.
		bw.write("Your java stop");
		bw.newLine();
		bw.write("Hyderabad");
		bw.close();
		fw.close();
		System.out.println("Created file successfully");
		
	}
	
	public static void main2(String[] args) throws IOException {
		File file=new File("C:\\mn\\test.txt");
		FileReader fr=new FileReader(file);
		BufferedReader br=new BufferedReader(fr);
		String line=br.readLine();
		
		while(line!=null) {
			System.out.println(line);
			line=br.readLine();
			
	}
		    br.close();
		    fr.close();
	

}
}
