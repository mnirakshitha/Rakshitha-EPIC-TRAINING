import java.util.Scanner;

public class SumofSquares {
    public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter number:");
		int n=sc.nextInt();
		int sum=0;
		for(int i=1;i<=n;i++) 
			sum=sum+(i*i);
		System.out.println("sum of squares:"+sum);
		sc.close();
		
	}
    
}
