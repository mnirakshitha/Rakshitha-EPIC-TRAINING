import java.util.Scanner;

public class AdminPassword {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.print("Name:");
	String name = sc.nextLine();
	System.out.print("Password:");
	String pass = sc.nextLine();
	if(name.equals("admin") && pass.equals("1234"))
		System.out.println("successful");
	else
		System.out.println("no entry!!!!");
	sc.close();
 }
}