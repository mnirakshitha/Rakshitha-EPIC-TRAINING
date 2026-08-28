import java.util.Scanner;

public class LastDup {
    public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter size:");
		int n=sc.nextInt();
		int[] arr=new int[n];
		System.out.println("Enter array elements:");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		boolean found=false;
		for(int i=n-1;i>=0;i--) {
			for(int j=i-1;j>=0;j--) {
				if(arr[i]==arr[j]) {
					System.out.println("last repeated element: "+arr[i]);
					found=true;
					break;
				}
			}
			if(found) {
				break;
			}
		}
		if(!found) {
			System.out.println("No Repeated elements!");
		}
		sc.close();
	}
    
}
