import java.util.Scanner;

public class StuPercent {
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter mark1:");
		int m1=sc.nextInt();
		System.out.print("Enter mark2:");
		int m2=sc.nextInt();
		System.out.print("Enter mark3:");
		int m3=sc.nextInt();
		System.out.print("Enter mark4:");
		int m4=sc.nextInt();
		System.out.print("Enter mark5:");
		int m5=sc.nextInt();
		int total=m1+m2+m3+m4+m5;
		float avg=total/5;
		float per=avg;
		System.out.println("Tota:"+total);
		System.out.println("Average:"+avg);
		System.out.println("Percentage:"+per);
		if (per>=35)
			System.out.println("Pass");
		else
			System.out.println("Fail");
		sc.close();
	}

    
}
