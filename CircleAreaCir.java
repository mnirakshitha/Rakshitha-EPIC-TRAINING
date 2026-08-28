import java.util.Scanner;

public interface CircleAreaCir {
    public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter radius:");
	double r = sc.nextDouble();
	double area = (3.14*(r*r));
	double circum = 2*3.14*r;
	System.out.println("Area:"+area);
	System.out.println("circumference:"+circum);
	sc.close();
	

 }
    
}
