import java.util.Scanner;

public class Calc {
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the first integer:");
		int a = sc.nextInt();
		System.out.print("Enter the second integer:");
		int b = sc.nextInt();
		System.out.println("1.Add");
		System.out.println("2.Subtract");
		System.out.println("3.Multiplication");
		System.out.println("4.Division");
		System.out.print("Enter your choice:");
		int n = sc.nextInt();
		switch(n) {
		case 1:
			System.out.println("Sum:"+(a+b));
		    break;
		case 2:
			System.out.println("Difference:"+(a-b));
			break;
		case 3:
			System.out.println("Product:"+(a*b));
		    break;
		case 4:
			System.out.println("Divide:"+(a/b));
			break;
		default:
			System.out.println("Invalid");
		}
		
		sc.close();
		}
    
}
