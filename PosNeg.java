import java.util.Scanner;

public class PosNeg {
    public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter your number:");
	int n = sc.nextInt();
	if(n>0)
		System.out.println("positive");
	else if(n==0)
	    System.out.println("Zero");
	else
		System.out.println("Negative");
	sc.close();
		
		
	}
    
}
