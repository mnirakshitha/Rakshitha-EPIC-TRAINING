import java.util.Arrays;

public class MissingPosInt {
    public static void main(String[] args) {
		        
		        int[] arr = {-3, 23, -4, 20, 22, 24};
		        System.out.println(Arrays.toString(arr));
		        int[] positive = new int[arr.length];
		        int k = 0;

		        for (int i = 0; i < arr.length; i++) {
		            if (arr[i] > 0) {
		                positive[k] = arr[i];
		                k++;
		            }
		        }
		        for (int i = 0; i < k - 1; i++) {
		            for (int j = 0; j < k - i - 1; j++) {

		                if (positive[j] > positive[j + 1]) {
		                    int temp = positive[j];
		                    positive[j] = positive[j + 1];
		                    positive[j + 1] = temp;
		                }
		            }
		        }
		        for (int i = 0; i < k - 1; i++) {

		            if (positive[i + 1] - positive[i] > 1) {
		                System.out.println("Missing value: " + (positive[i] + 1));
		                return;
		            }
		        }

		        System.out.println("No missing value found");
		        
		    }
    
}
