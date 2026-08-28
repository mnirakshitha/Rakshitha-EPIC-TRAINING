import java.util.Scanner;

public class HourMinSec {
    public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter total seconds:");
	int t=sc.nextInt();
	System.out.println("Hours:"+(t/3600));
	System.out.println("Minutes:"+((t%3600)/60));
	System.out.println("Seconds:"+(t%60));
	sc.close();
}
    
}
