package array;

public class Sum {
	public static void main(String[] args) {
		int [] marks={52,45,56,89,90};
		int sum=0;
		for(int i=0;i<marks.length;i++) {
			//marks[0]=100;
			
			//System.out.println(i+" "+marks[i]);
			sum=sum+marks[i];
			System.out.println("sum:"+sum);
		}
	}

}
