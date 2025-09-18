package array;

import java.util.Scanner;

public class Count {
	static  int [][] readMatrix(){
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the row and colms");
		int row=sc.nextInt();
		int col=sc.nextInt();
		int [][]matrix=new int [row][col];
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				matrix[i][j]=sc.nextInt();
			}
		}
		return matrix;
		
		
	}
	static void display(int[][] matrix) {
		for(int i=0;i<matrix.length;i++) {
			for(int j=0;j<matrix[i].length;j++) {
				System.out.print(matrix[i][j]+" ");
			}
			System.out.println();
		}
	}
	}





