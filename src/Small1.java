
public class Small1 {

	public static void main(String[] args) {
		int arr[]= {2,5,1,9,6};
		int i;
		int min=arr[0];
		int max=arr[0];
		int minIndex=0,maxIndex=0;
		System.out.println("array elements:");
		for(i=0;i<arr.length;i++) {
			if(arr[i]<min) {
				min=arr[i];
				minIndex=i;
				
			}
			else if(arr[i]>max) {
				max=arr[i];
				maxIndex=i;
			}
			System.out.println(arr[i]);
		}		
		 System.out.println("minimum element:"+min);
		 System.out.println("minimum index:"+minIndex);
		 System.out.println("maximum element:"+max);
		 System.out.println("maximum index:"+maxIndex);
		 
	}
		
	

}
