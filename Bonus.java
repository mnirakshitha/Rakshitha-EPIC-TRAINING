import java.util.Scanner;

public class Bonus {
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("experience:");
		int a = sc.nextInt();
	    System.out.print("Enter salary:");
	    int b = sc.nextInt();
	    if (a>=5 && b<50000)
	    	System.out.println("Bonus!!!");
	    else
	    	System.out.println("No Bonus :(");
	    sc.close();
	}
    
}
