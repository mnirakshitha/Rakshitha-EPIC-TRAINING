import java.util.Scanner;

public class SmallNum {
    public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    System.out.print("Enter value 1:");
		int a = sc.nextInt();
		System.out.print("Enter value 2:");
		int b = sc.nextInt();
		System.out.print("Enter value 3:");
		int c = sc.nextInt();
		if(a<b && a<b) 
			System.out.println(a);
		else if(b<a && b<c)
			System.out.println(b);
		else 
			System.out.println(c);
		sc.close();
		
		
	}
    
}
