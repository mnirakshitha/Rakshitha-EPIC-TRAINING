import java.util.Scanner;

public class Discount {
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter product name:");
		String p1=sc.next();
		System.out.print("Enter quantity:");
		int q1=sc.nextInt();
		System.out.print("Enter rate:");
		int r1=sc.nextInt();
		System.out.print("Enter product name:");
		String p2=sc.next();
		System.out.print("Enter quantity:");
		int q2=sc.nextInt();
		System.out.print("Enter rate:");
		int r2=sc.nextInt();
		System.out.print("Enter product name:");
		String p3=sc.next();
		System.out.print("Enter quantity:");
		int q3=sc.nextInt();
		System.out.print("Enter rate:");
		int r3=sc.nextInt();
		int a1= q1*r1;
		int a2= q2*r2;
		int a3= q3*r3;
		int total=a1+a2+a3;
		System.out.println(p1);
		System.out.println(p2);
		System.out.println(p3);
		if(total>=5000)
			System.out.println("Discount applied price:"+(total-(total*0.10)));
		else
			System.out.println("total price:"+total);
		sc.close();
	}

    
}
