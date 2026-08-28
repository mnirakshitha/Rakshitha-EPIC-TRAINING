import java.util.Scanner;

public class MergeArrayWithoutDup {
    public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter 1st array size:");
		int n=sc.nextInt();
		int[] arr1=new int[n];
		System.out.print("Enter 1st array elements:");
		for(int i=0;i<n;i++) {
			arr1[i]=sc.nextInt();		}
	
	   System.out.print("Enter 2nd array size:");
	   int m=sc.nextInt();
	   int[] arr2=new int[m];
	   System.out.print("Enter 2nd array elements:");
	   for(int i=0;i<n;i++) {
		   arr2[i]=sc.nextInt();
	   }
	   int i=0;
	   int j=0;
	   int lastprinted=Integer.MIN_VALUE;
	   System.out.println("Merged sorted array without duplicates: ");
	   while(i<n && j<m) {
		   if(arr1[i]<arr2[j]) {
			   if(arr1[i]!=lastprinted) {
				   System.out.println(arr1[i]+" ");
				   lastprinted=arr1[i];   
			   }
			   i++;
		   }
			   else if(arr1[i]>arr2[j]) {
				   if(arr2[j]!=lastprinted) {
				   System.out.println(arr2[j]+" ");
				   lastprinted=arr2[j];
				   }
				   j++;
		   }
			   else {
				   if(arr1[i]!=lastprinted) {
					   System.out.println(arr1[i]+" ");
					   lastprinted=arr1[i];
				   }
				   i++;
				   j++;
			   }
	   }
		   while(i<n) {
			   if(arr1[i]!=lastprinted) {
				   System.out.println(arr1[i]+" ");
				   lastprinted=arr1[i];
			   }
			   i++;
		   }
		   while(j<m) {
			   if(arr2[j]!=lastprinted) {
				   System.out.println(arr2[j]+" ");
				   lastprinted=arr2[j];
			   }
			   j++;
		   }
		  
		   
	   sc.close();
	   
	   
	   
	   }
}
