import java.util.Scanner;

public class CompoundAss {
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter an integer:");
		int a = sc.nextInt();
		System.out.println("plus equals:"+(a+=2));
		System.out.println("minus equals:"+(a-=2));
		System.out.println("product equals:"+(a*=2));
		System.out.println("divide equals:"+(a/=2));
		System.out.println("modulus equals:"+(a%=2));
		sc.close();
		
	}

    
}
