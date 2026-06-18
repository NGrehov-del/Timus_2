import java.util.Scanner;

public class Timus_1293 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        System.out.println(2 * n * a * b);
        scanner.close();
    }
}