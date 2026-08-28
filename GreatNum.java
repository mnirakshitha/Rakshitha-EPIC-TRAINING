import java.util.Scanner;

public class GreatNum {
    public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter first int:");
	int a = sc.nextInt();
	System.out.print("Enter second int:");
	int b = sc.nextInt();
	System.out.println("Greatest integer");
	if(a>b)
		System.out.println(a);
	else
		System.out.println(b);
	sc.close();
	}
    
}
