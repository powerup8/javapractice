import java.util.Scanner;

public class Small {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.print("enter array size:");
		int n=input.nextInt();
		System.out.print("enter array elements:");
		int arr[]=new int[n];
		int i;
		for(i=0;i<arr.length;i++) {
			System.out.print("element"+(i+1)+":");
			arr[i]=input.nextInt();
			
		}
		int min=arr[0];
		int max=arr[0];
		int minindex=0,maxindex=0;
		for(i=0;i<arr.length;i++) {
			if(arr[i]<min) {
				min=arr[i];
				minindex=i;
			}
			else if(arr[i]>max) {
				max=arr[i];
				maxindex=i;
			}
		}
		System.out.println("minimum element:"+min);
		System.out.println("maximum element:"+max);
		System.out.println("minimum index:"+minindex);
		System.out.println("maximum index:"+maxindex);
	
		
	}

}
