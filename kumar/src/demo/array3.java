package demo;

import java.util.Scanner;

public class array3 {
	public static void main(String[] arg) {
	Scanner sc = new Scanner (System.in);
	System.out.println ("enter the size of an array");
	int size = sc.nextInt();
	int a[] = new int [size];
	System.out.println ("enter the array elements");
	for (int i =0; i< size; i++) {
		a[i]= sc.nextInt();
	}
	System.out.println ("search for the index value");
	int x =sc.nextInt();
		for(int i= 0; i<a.length; i++) {
			if (a[i] == x)
		{
	System.out.println ("x found at index :"+ i);
	}
}
}
	
}

