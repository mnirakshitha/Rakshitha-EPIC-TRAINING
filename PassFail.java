import java.util.Scanner;

public class PassFail {
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter mark1:");
		int m1=sc.nextInt();
		System.out.print("Enter mark2:");
		int m2=sc.nextInt();
		System.out.print("Enter mark3:");
		int m3=sc.nextInt();
		if(m1>=35 && m2>=35 && m3>=35)
			System.out.println("Pass");
		else
			System.out.println("Fail");
		sc.close();
		}
    
}
