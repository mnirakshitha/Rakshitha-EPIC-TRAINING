import java.util.Arrays;

public class TrainArrDep {
    public static void main(String[] args) {
		int[] arrival = {900,905,930,920};
		int[] departure = {910,940,915,930};
		for (int i = 0; i < arrival.length-1; i++) {
			for ( int j = 0; j < arrival.length-i-1; j++) {
				if(arrival[j] > arrival[j+1]) {
					int temp = arrival[j];
					arrival[j] = arrival[j+1];
					arrival[j+1] = temp; 
				}
				
			}
		}
		for (int i = 0; i < departure.length-1; i++) {
			for ( int j = 0; j < departure.length-i-1; j++) {
				if(departure[j] > departure[j+1]) {
					int temp = departure[j];
					departure[j] = departure[j+1];
					departure[j+1] = temp;
				}
				
			}
		}
		System.out.println(Arrays.toString(arrival));
		System.out.println(Arrays.toString(departure));
		int i = 0;
		int j = 0;
		int platform = 0;
		int max = 0;
		while(i < arrival.length && j <departure.length) {
			if(arrival[i] <= departure[j]) {
				platform++;
				if(platform > max) {
					max = platform;
				}
				i++;
			}
			else {
				platform--;
				j++;
			}
			
		}
		
	   System.out.println("minplatform:"+max); 
	}
    
}
