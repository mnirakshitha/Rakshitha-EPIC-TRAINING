import java.util.Scanner;

public class RemDup {
    public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
    System.out.println("Enter size of array 1:");
    int n1=sc.nextInt();
   
    int[] arr1=new int[n1];
    
    System.out.println("Enter array 1 elements:");
    for(int i=0;i<n1;i++) {
    	arr1[i]=sc.nextInt();
    }
   
    System.out.println("Enter size of array 2:");
    int n2=sc.nextInt();
    int[] arr2=new int[n2];
   
    System.out.println("Enter array 2 elements:");
    for(int i=0;i<n2;i++) {
    	arr2[i]=sc.nextInt();
    }
   
    int[] merge=new int[n1+n2];
    
    for(int i=0;i<n1;i++) {
    	merge[i]=arr1[i];
    }
    for(int i=0;i<n2;i++) {
    	merge[n1+i]=arr2[i];
    }
    
    int n = merge.length;
    
    System.out.println("After merging: ");
    for(int i=0;i<n;i++) {
    	System.out.print(merge[i]+" ");
    	
    }
    for(int i=0;i<n-1;i++) {
    	for(int j=0;j<n-1-i;j++) {
    		if(merge[j]>merge[j+1]){
    			int temp=merge[j];
    			merge[j]=merge[j+1];
    			merge[j+1]=temp;
    			
    		}
    	}
    }
    
    System.out.println("\nAfter sorting: ");
    for(int i=0;i<n;i++) {
    	System.out.print(merge[i]+" ");
    }
    
    int k = 1;
    for(int i = 1; i < n; i++) {
    	if(merge[i] != merge[k-1]) {
    		merge[k] = merge[i];
    		k++;
    	}
    }
    
    System.out.println("\nAfter removing duplicate: ");
    for(int i=0;i<k;i++) {
    	System.out.print(merge[i]+" ");
    }
    sc.close();
    }
    
}
