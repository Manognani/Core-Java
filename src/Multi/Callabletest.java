package Multi;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Callabletest implements Callable<String> {//  implements with callable interface

	@Override
	public String call() throws Exception {             // override call() mehtod.
		return "Your Java Stop";
	}  
public static void main(String[] args) throws InterruptedException, ExecutionException {
	ExecutorService es=Executors.newSingleThreadExecutor(); // using this executor service to crate thread 1. 
	Future<String> fut=es.submit(new Callabletest());   // 
	System.out.println(fut.get());
	es.shutdown();
}
}
