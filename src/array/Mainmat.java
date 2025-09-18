package array;

import java.util.Scanner;

public class Mainmat {
	public static void main(String[] args) {
		Scanner sc =new  Scanner(System.in);
		System.out.println("enter the order of the row and col in matrix");
		int row=sc.nextInt();
		int col=sc.nextInt();
		
		int [][] mat=new int[row][col];
		System.out.println("enter the+row*col  +enter element rowwise");
		for(int i=0;i<mat.length;i++) {
			for(int j=0;j<mat[i].length;j++) {
				mat[i][j]=sc.nextInt();
			}
		}
	}

}
