package EXERCICE6;

public class versionséquentielle {
	    public static double newtonSqrt(double n) {
	        double x = n;
	        double epsilon = 0.000001;
	        if (n == 0) return 0;
	        while (Math.abs(x - n / x) > epsilon) {
	            x = (x + n / x) / 2;
	        }
	        return x;
	    }   
	}


