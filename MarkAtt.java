import java.util.Scanner;

public class MarkAtt{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Mark:");
		int marks = sc.nextInt();
		System.out.print("Enter attendance percentage:");
		int a = sc.nextInt();
		if(marks>=60 && a>=75)
			System.out.println("Eligible");
		else
			System.out.println("Not Eligible");
		sc.close();
	}
	

}
