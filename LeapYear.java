package com.codegnan.operatorexamples;
import java.util.Scanner;

public class LeapYear {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
        System.out.print("Enter year: ");
        int y = scanner.nextInt();
        boolean isLeap = (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
        System.out.println(isLeap ? "Leap Year" : "Not Leap Year");
        scanner.close();

	}

}
