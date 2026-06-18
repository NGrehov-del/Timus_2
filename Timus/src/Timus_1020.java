import java.util.Locale;
import java.util.Scanner;

public class Timus_1020 {
    public static void main(String[] args) {
        // Устанавливаем локаль для корректного чтения чисел с точкой
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);  // ВАЖНО: используем американский формат чисел
        
        int n = scanner.nextInt();
        double r = scanner.nextDouble();
        
        double[] x = new double[n];
        double[] y = new double[n];
        
        for (int i = 0; i < n; i++) {
            x[i] = scanner.nextDouble();
            y[i] = scanner.nextDouble();
        }
        
        double length = 2 * Math.PI * r;
        for (int i = 0; i < n; i++) {
            int next = (i + 1) % n;
            double dx = x[i] - x[next];
            double dy = y[i] - y[next];
            length += Math.sqrt(dx * dx + dy * dy);
        }
        
        System.out.printf("%.2f\n", length);
        scanner.close();
    }
}
