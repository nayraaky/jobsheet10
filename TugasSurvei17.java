import java.util.Scanner;

public class TugasSurvei17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] survei = new int[10][6];

        for (int i = 0; i < 10; i++) {
            System.out.println("Input survei responden ke-" + (i + 1));
            for (int j = 0; j < 6; j++) {
                System.out.print("Pertanyaan ke-" + (j + 1) + " (1-5): ");
                survei[i][j] = sc.nextInt();
            }
        }

        System.out.println("\n================================");
        System.out.println("Rata-rata nilai setiap responden: ");

        for (int i = 0; i < 10; i++) {
            int total = 0;
            for (int j = 0; j < 6; j++) {
                total += survei[i][j];
            }
            double rata2 = total / 6.0;
            System.out.println("Responden " + (i + 1) + ": " + rata2);
        }

        System.out.println("\n================================");
        System.out.println("Rata-rata nilai setiap pertanyaan:");  
        
        for (int j = 0; j < 6; j++) {
            int total = 0;
            for (int i = 0; i < 10; i++) {
                total += survei[i][j];
            }
            double rata2 = total / 10.0;
            System.out.println("Pertanyaan " + (j + 1) + ": " + rata2);
        }

        sc.close();
    }
}
