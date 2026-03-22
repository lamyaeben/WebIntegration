package EXERCICE6;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public class Parallel {
	 static ExecutorService executor = Executors.newFixedThreadPool(5);
	 public static void execute() {
    for (int i = 0; i <= 50000; i += 1001) {
            int startRange = i;
            int endRange = i + 1001;
				try {
					executor.execute(() -> {
					    for (int j = startRange; j < endRange && j <= 50000; j++) {
					        double result = versionséquentielle.newtonSqrt(j);
					        System.out.println("racine" + j + " = " + result);
					    }
					});
				} catch (Exception e) {	
				}
    }   
    }
}