import java.util.Scanner;

public class ShiftOper {
    public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter Integer:");
	int num=sc.nextInt();
	System.out.println("multiply by 2:"+(num<<1)); // <<2 (num*4) <<3 (num*8)
	System.out.println("divide by 2:"+(num>>1)); // >>2 (num/4) >>3 (num/8)
	sc.close();
}
    
}
