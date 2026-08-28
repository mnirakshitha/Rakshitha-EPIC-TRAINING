import java.util.Scanner;

public class Average {
    public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of elements:");
		int n=sc.nextInt();
		System.out.println("Enter the numbers:");
		int[] arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		int sum=0;
		for(int i=0;i<n;i++) {
			sum=sum+arr[i];
			}
		double avg=(double)sum/n;
		System.out.println("Average number:"+avg);
		
		sc.close();
		
		
		}

    
}
