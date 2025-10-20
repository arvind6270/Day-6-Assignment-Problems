package com.codegnan.operatorexamples;
import java.util.Scanner;

public class DivisibleBy5 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
        System.out.print("Enter integer: ");
        int n = scanner.nextInt();
        String result = (n % 5 == 0) ? "Divisible by 5" : "Not divisible by 5";
        System.out.println(result);
        scanner.close();

	}

}
