import java.util.Scanner;

public class BmiCalc {
    public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter your weight in kgs:");
		float w=sc.nextFloat();
		System.out.print("Enter your height in meters:");
		float h=sc.nextFloat();
		float bmi=w/(h*h);//weight/m square
		System.out.println("BMI:"+bmi);
		if(bmi>=30.0)
			System.out.println("Obese");
		else if(bmi>=25.0)
			System.out.println("Over weight");
		else if(bmi>=18.5)
			System.out.println("Normal weight");
		else
			System.out.println("Under weight");
		sc.close();
	}

    
}
