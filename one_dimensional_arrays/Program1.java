package one_dimensional_arrays;

import java.util.Scanner;

public class Program1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter size of an array: ");
		int n=sc.nextInt();
		int arr[]=new int[n];
		System.out.print("Enter the elements: ");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<arr.length;i++) {
			System.out.println(i+" -> "+arr[i]+" ");
		}
		sc.close();
	}
}
