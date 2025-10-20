package com.codegnan.operatorexamples;
import java.util.Scanner;

public class PosNegZeroTeranary {

	public static void main(String[] args) {
		 Scanner scanner = new Scanner(System.in);
	        System.out.print("Enter number: ");
	        double n = scanner.nextDouble();
	        String res = (n > 0) ? "Positive" : ((n < 0) ? "Negative" : "Zero");
	        System.out.println(res);
	        scanner.close();
		
	}

}
