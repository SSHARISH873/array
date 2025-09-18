package array;

public class Newarray {
	public static void main(String[] args) {
		
		int []arr= {1,2,3,4};
		int []res=new int[arr.length];
		
		
		for(int i=0; i<arr.length;i++ ) {
			 res[i]=1;
			for(int j=0;j<arr.length;j++) {
				if(j!=i)
					 res[i]*=arr[j];
				
			}
		
	}
		for(int i=0;i<arr.length;i++) {
			System.out.print(res[i]+" ");
		}

}
}