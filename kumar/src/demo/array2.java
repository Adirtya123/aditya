package demo;
import java.util.*;

public class array2 {
	public static void main(String[] arg) {
	Scanner sc = new Scanner (System.in);
	System.out.println ("enter the size of an array");
	int size = sc.nextInt();
	int a[] = new int [size];
	System.out.println ("enter the array elements");
	for (int i =0; i< a.length; i++) {
		a[i]= sc.nextInt();
	}
		for(int i:a) 
		{
	System.out.println (i);
	}
}
}