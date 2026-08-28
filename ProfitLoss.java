import java.util.Scanner;

public class ProfitLoss{
    public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Cost Price:");
		float c=sc.nextFloat();
		System.out.println("Enter Selling Price:");
		float s=sc.nextFloat();
		if (s>c)
			System.out.println("Profit:"+(s-c));
		else
			System.out.println("Loss:"+(c-s));
		sc.close();
	}
}