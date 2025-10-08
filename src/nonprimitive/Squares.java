package nonprimitive;

public class Squares {

	public static void main(String[] args) {
		int a[][]= {{2,3,5},{0,1,3},{1,2,4}};
		int b[][]=new int[3][3];
		int i,j;
		System.out.println("matrix1:");
		for(i=0;i<a.length;i++) {
			for(j=0;j<a[i].length;j++) {
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}
		System.out.println("Matirx2:");
		for(i=0;i<b.length;i++) {
			for(j=0;j<b[i].length;j++) {
				b[i][j]=a[i][j]*a[i][j];
				System.out.print(b[i][j]+" ");
			}
			System.out.println();
		}
						
	
	}

}
