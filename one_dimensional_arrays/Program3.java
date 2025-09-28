package one_dimensional_arrays;

import java.util.Scanner;

public class Program3 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the size of an array: ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.print("Enter the elements: ");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		int sum=0;
		int average=0;
		for(int i:arr) {
			sum+=i;
			average=sum/size;
		}
		
		System.out.println("Sum : "+sum);
		System.out.println("Average : "+average);
		sc.close();
	}
}
