import java.util.Scanner;

public class Eligiblity {
    public static void main(String[] args) {
		
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter your age:");
	int age = sc.nextInt();
	if (age>=18)
		System.out.println("Eligible");
	else 
		System.out.println("Not Eligible ");
	sc.close();

	}
    
}
