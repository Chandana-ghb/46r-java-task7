package Two_dimensional_arrays;

import java.util.Scanner;

public class Program4 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter no of rows of first matrix: ");
		int rows=sc.nextInt();
		System.out.print("Enter no of cols of first matrix: ");
		int cols=sc.nextInt();
		int arr1[][]=new int[rows][cols];
		System.out.print("Enter no of rows of second matrix: ");
		int rows1=sc.nextInt();
		System.out.print("Enter no of cols of second matrix: ");
		int cols1=sc.nextInt();
		int arr2[][]=new int[rows1][cols1];
		System.out.println("Enter elements of first matrix: ");
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				arr1[i][j]=sc.nextInt();
			}
		}
		
		System.out.println("Enter elements of second matrix: ");
		for(int i=0;i<rows1;i++) {
			for(int j=0;j<cols1;j++) {
				arr2[i][j]=sc.nextInt();
			}
		}
		
		int result[][]=new int[rows][cols1];
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols1;j++) {
				result[i][j]=0;
				for(int k=0;k<cols;k++) {
					result[i][j]+=arr1[i][k]*arr2[k][j];
				}
			}
		}
		System.out.println("result matrix after multiplication: ");
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols1;j++) {
				System.out.print(result[i][j]+" ");
			}
			System.out.println();
		}
		sc.close();
	}
}
