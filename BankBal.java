import java.util.Scanner;
public class BankBal {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		float initial = 5000;
		System.out.println("Initial Balance:"+initial);
		System.out.println("1.Deposit");
		System.out.println("2.Withdraw");
		System.out.print("Enter your choice:");
		int ch = sc.nextInt();
		if (ch==1) {
			System.out.print("Enter deposit amount:");
			float dep=sc.nextFloat();
			System.out.println("New total:"+(initial+dep));
		}
		else if (ch==2) {
			System.out.print("Enter withdrawal amount:");
		    float draw=sc.nextFloat();
		    System.out.println("New total:"+(initial-draw));
		}
		else
			System.out.println("Invalid Input");
		sc.close();
		}
		
	} 
