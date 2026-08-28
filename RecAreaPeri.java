import java.util.Scanner;

public class RecAreaPeri {
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter lenght:");
		int l = sc.nextInt();
		System.out.print("Enter Breadth:");
		int b = sc.nextInt();
		float area = l*b;
		float perimeter=2*(l+b);
		System.out.println("Area:"+area);
		System.out.println("Perimeter:"+perimeter);
		sc.close();
		
		 
	}

    
}
