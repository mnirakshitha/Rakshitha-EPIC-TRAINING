import java.util.Scanner;

public class IncDec {
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter value:");
		int a =sc.nextInt();
		System.out.println("a++:"+(a++));
		System.out.println("++a:"+(++a));
		System.out.println("a--:"+(a--));
		System.out.println("--a:"+(--a));
		sc.close();
		
	}
    
}
