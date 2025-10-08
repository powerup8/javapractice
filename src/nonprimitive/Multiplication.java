package nonprimitive;

public class Multiplication {
	public static void main(String[] args) {
		int a[][]= {{1,2,3},{4,5,6},{7,8,9}};
		int b[][]= {{1,2,3},{4,5,6},{7,8,9}};
		int c[][]=new int[3][3];
		int i,j,k;
		System.out.println("Matrix1:");
		for(i=0;i<a.length;i++) {
			for(j=0;j<a[i].length;j++) {
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}
		System.out.println("Matrix 2:");
		for(i=0;i<b.length;i++) {
			for(j=0;j<b[i].length;j++) {
				System.out.print(b[i][j]+" ");
			}
			System.out.println();
		}
		System.out.println("Matrix 3:");
		for(i=0;i<c.length;i++) {
			for(j=0;j<c[i].length;j++) {
				for(k=0;k<c[j 
				            ].length;k++) {
				c[i][j]=a[i][k]*b[k][j];
				System.out.print(c[i][j]+" ");
				}
			}System.out.println();
			}
		
	}

}
