import java.util.Arrays;
import java.util.Scanner;

public class Timus_1025 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int k = scanner.nextInt();
        int[] groups = new int[k];
        
        for (int i = 0; i < k; i++) {
            groups[i] = scanner.nextInt();
        }
        
        Arrays.sort(groups);
        int votes = 0;
        for (int i = 0; i < k / 2 + 1; i++) {
            votes += groups[i] / 2 + 1;
        }
        
        System.out.println(votes);
        scanner.close();
    }
}