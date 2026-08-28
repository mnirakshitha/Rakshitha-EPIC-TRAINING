import java.util.Scanner;

public class Bill {
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		float rateperunit=5;
		System.out.print("Enter units used:");
		int units=sc.nextInt();
		float bill=rateperunit*units;
		if(bill>1500) 
			System.out.println("Bill after Surcharge is added:"+(bill+(bill*0.10)));
		else
		System.out.println("Bill:"+bill);
		sc.close();
	}
    
}
