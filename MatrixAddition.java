import java.util.Scanner;
public class MatrixAddition
{
	public static void main(String[] args) {
	    Scanner in = new Scanner(System.in);
        System.out.println("Enter the number of rows:");
	    int row = in.nextInt();
        System.out.println("Enter the number of columns:");
	    int col = in.nextInt();
		int[][] arr1 = new int[row][col];
		int[][] arr2 = new int[row][col];
		
		System.out.println("Enter the elements of first matrix:");
		for(int i=0;i<row;i++){
		    for(int j=0;j<col;j++){
		        arr1[i][j] = in.nextInt();
		    }
		}
		System.out.println("Enter the elements of second matrix:");
		for(int i=0;i<row;i++){
		    for(int j=0;j<col;j++){
		        arr2[i][j] = in.nextInt();
		    }
		}
	
		for(int i=0;i<row;i++){
		    for(int j=0;j<col;j++){
		        arr1[i][j]=arr1[i][j]+arr2[i][j];
		    System.out.print(arr1[i][j]+" ");
		    }

		    System.out.println();
	}
		in.close();
		
	}
}
