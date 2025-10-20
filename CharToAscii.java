package com.codegnan.operatorexamples;

import java.util.Scanner;

public class CharToAscii {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Character:");
		char ch=scanner.next().charAt(0);
		int ascii=(int) ch;
		System.out.println(ascii);
		scanner.close();
	}

}
