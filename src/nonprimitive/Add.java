package nonprimitive;

public class Add {

	public static void main(String[] args) {
		int m1[][]= {{1,2,3},{4,5,6},{7,8,9}};
		int m2[][]= {{9,8,7},{6,5,4},{3,2,1}};
		int m3[][]=new int[3][3];
		int i,j;
		System.out.println("Matrix 1:");
		for(i=0;i<m1.length;i++) {
			for(j=0;j<m1[i].length;j++) {
				System.out.print(m1[i][j]+" ");
			}
			System.out.println();
		}
		System.out.println("Matrix 2:");
		for(i=0;i<m2.length;i++) {
			for(j=0;j<m2[i].length;j++) {
				System.out.print(m2[i][j]+" ");
			}
			System.out.println();
		}
		System.out.println("Matrix 3:");
		for(i=0;i<m3.length;i++) {
			for(j=0;j<m3[i].length;j++) {
				m3[i][j]=m1[i][j]+m2[i][j];
				System.out.print(m3[i][j]+" ");
			}
			System.out.println();
		}
		

	}

}
