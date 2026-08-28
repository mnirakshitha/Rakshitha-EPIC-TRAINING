import java.util.Scanner;
public class CelFah  {
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("1.Celcius to Fahrenheit");
		System.out.print("2.Faherenheit to Celcius");
		System.out.print("Enter your choice:");
		int n = sc.nextInt();
		switch(n) {
		case 1:
		System.out.print("Enter Celcius:");
		float cel = sc.nextFloat();
		float fah = (cel*9)/5+32;
		System.out.println("fahernheit:"+fah);
		break;
		case 2:
			System.out.print("Enter Faherenheit:");
			float fah1 = sc.nextFloat();
			float cel1 = (fah1-31)*5/9;
			System.out.println("Celcius:"+cel1);
		break;
		default:
			System.out.println("Invalid Input");}
		sc.close();
	}
    
}
