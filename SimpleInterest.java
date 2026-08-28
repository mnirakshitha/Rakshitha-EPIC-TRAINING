import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter principal amount:");
		int p=sc.nextInt();
		System.out.println("Enter rate percentage:");
		int r=sc.nextInt();
		System.out.println("Enter years:");
		int t=sc.nextInt();
		double si=(p*r*t)/100;
		//double total=si-p;
		System.out.println("Simple interest:"+si);
		//System.out.println("Total:"+total);
		sc.close();
	}

    
}
