package EXERCICE6;

public class Main {

	public static void main(String[] args) {
		//main1();
		main2();
	}
  public static void main1() {
	        long start = System.currentTimeMillis();
	        for (int i = 0; i <= 50000; i++) {
	            double result = versionséquentielle .newtonSqrt(i);
	            System.out.println("racine de " + i + " = " + result);
	        }
	        long end = System.currentTimeMillis();
	        System.out.println("Temps séquentiel = " + (end - start) + " ms");
  }
  public static void main2() {
	  long start = System.currentTimeMillis() ;
	  Parallel.execute();
	  long end = System.currentTimeMillis();
      System.out.println("Temps séquentiel = " + (end - start) + " ms");
  } 
	}




