public class Pattern {
    public static void main(String[] args) {
		for(int i=1;i<=5;i++) {
			for(int s=1;s<=5-i;s++) {
				System.out.print(" ");
			}
			for(int j=1;j<=2*i-1;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		for(int i=1;i<=5;i++) {
			for(int s=1;s<=i-1;s++) {
				System.out.print(" ");
			}
			for(int j=1;j<=2*(5-i)+1;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
    
}
