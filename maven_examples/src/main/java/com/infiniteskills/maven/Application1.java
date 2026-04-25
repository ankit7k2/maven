package com.infiniteskills.maven;

import java.util.Scanner;

import org.apache.commons.lang3.StringUtils;

public class Application1 {
		public static void main(String[]args) {
			System.out.println("Hello World");
			Scanner sc=new Scanner (System.in);
			if(isNumeric(sc.nextLine())) {
				System.out.println("The provided string is numeric");
			}
			else {
				System.out.println("The provided string is valid");
			}
			sc.close();
		}
		
		private static boolean isNumeric(String nextLine) {
			return StringUtils.isNumeric(nextLine);
			
		}
}
