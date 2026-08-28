import java.util.Scanner;

public class ClimbingTheLeaderBoard {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("enter n values:");
        int n = sc.nextInt();

        System.out.println("enter ranked values:");
        int[] ranked = new int[n];
        int count = 0;
        
        for (int i = 0; i < n; i++) {

            int score = sc.nextInt();

            if (count == 0 || score != ranked[count - 1]) {
                ranked[count] = score;
                count++;
            }
        }
        System.out.println("enter m values:");
        int m = sc.nextInt();
        System.out.println("enter player values:");
        int[] player = new int[m];

        for (int i = 0; i < m; i++) {
            player[i] = sc.nextInt();
        }

        
        int j = count - 1;

        for (int i = 0; i < m; i++) {

            while (j >= 0 && player[i] >= ranked[j]) {
                j--;
            }

            System.out.println(j + 2);
        }

        sc.close();
    }
    
}
