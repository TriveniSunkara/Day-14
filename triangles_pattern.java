package com.codegnan.patterns;

import java.util.Scanner;

public class triangles_pattern {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		// Top hollow triangle
        for (int i = 0; i < n; i++) {
            // leading spaces
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }

            // stars with spaces
            for (int j = 0; j < n - i; j++) {
                if (i == 0 || j == 0 || j == n - i - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
                System.out.print(" ");
            }
            System.out.println();
        }

        // Bottom reverse hollow triangle
        for (int i = n - 2; i >= 0; i--) {
            // leading spaces
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }

            // stars with spaces
            for (int j = 0; j < n - i; j++) {
                if (i == 0 || j == 0 || j == n - i - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}