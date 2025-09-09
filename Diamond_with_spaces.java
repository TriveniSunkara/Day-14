package com.codegnan.patterns;

import java.util.Scanner;

public class Diamond_with_spaces {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int space=0;
		for(int i=0;i<n;i++)
		{
			for(int j=n-i;j>0;j--)
			{
				System.out.print(" ");
			}
			System.out.print("*");
			for(int j=0;j<space;j++)
			{
				System.out.print(" ");
			}
			if(i!=0)
			System.out.print("*");
			space+=2;
			System.out.println();
		}
		space-=4;
		for(int i=0;i<n-1;i++)
		{
			for(int j=0;j<=i+1;j++)
			{
				System.out.print(" ");
			}
			System.out.print("*");
			for(int j=0;j<space;j++)
			{
				System.out.print(" ");
			}
			if(i!=n-2)
			System.out.print("*");
			space-=2;
			System.out.println();
		}
	}

}
