package javapractice;

public class Array {

	public static void main(String[] args) {
		 int arr[]= {1,2,3,4,5,6};
		 int sum=0;
		 int i=0;
		 while(i<arr.length) {
			 System.out.println(arr[i]);
			 sum+=arr[i];
			 i++;
			
		 }
		 System.out.println(sum);
	}

}
