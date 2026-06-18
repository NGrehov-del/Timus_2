import java.util.Scanner;

public class Timus_1209 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long n = scanner.nextLong();
        
        for (long i = 0; i < n; i++) {
            long k = scanner.nextLong() - 1;
            long t = (long) Math.floor((Math.sqrt(8 * k + 1) - 1) / 2);
            
            if (k == t * (t + 1) / 2) {
                System.out.print("1 ");
            } else {
                System.out.print("0 ");
            }
        }
        scanner.close();
    }
}