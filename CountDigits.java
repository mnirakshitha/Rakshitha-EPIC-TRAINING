import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter digits:");
	int n=sc.nextInt();
    if(n<0) {
    	n=-n;
    }
    if(n==0) {
    	System.out.println(1);
    }
    int count=0;
    while(n>0) {
    	count++;
    	n=n/10;
    }
	System.out.println(count);
	sc.close();
	}
    
}
