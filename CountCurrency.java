import java.util.Scanner;
public class CountCurrency  {
    public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter amount:");
		int a=sc.nextInt();
		int[] den= {500,200,100,50,20,10,5,2,1};
		for(int coin:den) {  //the colon means "in". It is the syntax for an Enhanced for loop (also called a for-each loop)
			if(a>=coin) {
				int count =a/coin;
			    a= a % coin;
			    System.out.println("₹ " + coin + " : " + count);
			}
		}
		sc.close();
	}
    
}
