package array;

import java.util.Scanner;

public class Midclock {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter hour and minutes");
		int hr=sc.nextInt();
		int min=sc.nextInt();
		double hangle=hr*30;
		double minangle=min*6;
		double angle =hangle-minangle;
		if(angle<0)
			angle=angle*-1;
		if(angle>180)
			angle=angle-180;
		System.out.println("least angle is"+angle);
	}

}
