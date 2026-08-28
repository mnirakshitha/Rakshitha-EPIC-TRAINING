import java.util.Scanner;

public class SwapNum {
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter num1:");
		int a = sc.nextInt();
		System.out.print("Enter num2:");
		int b = sc.nextInt();
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println(a);
		System.out.println(b);
		sc.close();
		
	}
    
}
