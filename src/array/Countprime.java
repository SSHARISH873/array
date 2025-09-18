package array;

import java.util.Scanner;

public class Countprime {
	static boolean isprime(int ele) {
		if(ele<=1)
			return false;
		for(int i=2;i*i<=ele;i++) {
			if(ele%i==0)
				return true;
			
		}
		return false;
	}
	
	
	static int countprime(int[][] x) {
		int count=0;
		for(int i=0;i<x.length;i++) {
			for(int j=0;j<=x[i].length;j++) {
				if(isprime(x[i][j]))
					count++;
			}
		}
		return count;
	}
	
		
		
		
	
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("enter the row and col in matrix");
		int row=sc.nextInt();
		int col=sc.nextInt();
		int [][] mat=new int[row][col];
		System.out.println("enter the "+row*col+" matrix element rowwise:");
		for(int i=0;i<mat.length;i++) {
			for(int j=0;j<mat[i].length;j++) {
			mat	 [i][j]=sc.nextint();
				System.out.print(mat[i][j]+" ");
				
			}
			System.out.println();
		}
		int pc=countprime(mat);
		System.out.println("number of prime numbers in matrix is "+pc);
	
		
	}

}
