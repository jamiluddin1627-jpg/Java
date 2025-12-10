package MathMethod_Pack;

import java.lang.Math;

public class MathMethod {

	public static void main(String[] args) {
		 
		double a = 110.50;
		double b = -3.87;
		int x = 5;
		int y = 3;
		//int z = 6;
		double t = 0.00;
		double c = 0.00;
		
		double radians = Math.toRadians(a);
        double degree = Math.toDegrees(radians);
        int min = Math.min(x, y);
        int max = Math.max(x, y);
        double pow = Math.pow(x, y);
        double tan = Math.sin(t);
        double cos = Math.cos(c);
        double squareroot = Math.sqrt(x);
        double copysign = Math.copySign(x, y);
        double round = Math.round(b);
        int abs = (int) Math.abs(b);
        
        System.out.println("Radians: "+radians);
        System.out.println("Degree: "+degree);
        System.out.println("Minimum: "+min);
        System.out.println("Maximum: "+max);
        System.out.println("5 to the power 3 (5^3): "+pow);
        System.out.println("tan(0): "+tan);
        System.out.println("cos0: "+cos);
        System.out.println("square_root: "+squareroot);
        System.out.println("copysign: "+copysign);
        System.out.println("Round of b: "+round);
        System.out.println("Absolute value of b: "+abs);
	}

}