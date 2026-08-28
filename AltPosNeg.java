import java.util.Arrays;
import java.util.Scanner;

public class AltPosNeg {
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] arr = {1,3,-4,-6,4};
		System.out.println(Arrays.toString(arr));
		int pos = 0;
		int neg = 0;
		while (pos < arr.length && neg < arr.length) {
			while (pos < arr.length && arr[pos] < 0) 
				pos++;
			while (neg < arr.length && arr[neg] >= 0) 
				neg++;
			if(pos < arr.length) {
			System.out.print(arr[pos]+" ");
			pos++;
			}
		if(neg < arr.length){
		System.out.print(arr[neg]+" ");
		neg++;
		}
	
	}
		sc.close();
		}
    
}
