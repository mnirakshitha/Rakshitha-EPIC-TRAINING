import java.util.Scanner;

public class NetSalary {
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your salary:");
		int sal=sc.nextInt();
		double hra=(sal*(40.0/100));//can use (sal*0.40) instead - (why not int? no, because java does integer didvision)
		double da=(sal*(40.0/100));
		double pf=(sal*(12.0/100));
		double gross=sal+hra+da;
		double netsal=gross-pf;
		System.out.println("House Rent Allowance:"+hra);
		System.out.println("Dearness Allowance:"+da);
		System.out.println("Provident Fund:"+pf);
		System.out.println("Net Salary:"+netsal);
		sc.close();
	}
    
}
