import java.util.Scanner;

public class Timus_1197 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] dx = {-2, -1, 1, 2, 2, 1, -1, -2};
        int[] dy = {1, 2, 2, 1, -1, -2, -2, -1};
        
        for (int i = 0; i < n; i++) {
            String pos = scanner.next();
            int x = pos.charAt(0) - 'a';
            int y = pos.charAt(1) - '1';
            int moves = 0;
            
            for (int j = 0; j < 8; j++) {
                int nx = x + dx[j];
                int ny = y + dy[j];
                if (nx >= 0 && nx < 8 && ny >= 0 && ny < 8) {
                    moves++;
                }
            }
            
            System.out.println(moves);
        }
        scanner.close();
    }
}