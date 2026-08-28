import java.util.Scanner;

public class Multiplesof5 {
    public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter number:");
		int num=sc.nextInt();
		int sum=0;
		for(int i=1;i<=num;i++) {
			if(i%5==0) {
				sum=sum+i;
			}
		}
		System.out.println("Sum of multiples of 5:"+sum);
		sc.close();
		}
}
