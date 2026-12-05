import java.util.Scanner;

public class BioskopWithScanner17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int baris, kolom, menu;
        String nama, next;

        String[][] penonton = new String[4][2];

        do {
            System.out.println("\n=== Daftar menu ===");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu: ");
            menu = sc.nextInt();
            sc.nextLine();

            switch (menu) {
                case 1:
                    while (true) {
                        System.out.print("Masukkan nama: ");
                        nama = sc.nextLine();

                        while (true) {
                            System.out.print("Masukkan baris: ");
                            baris = sc.nextInt();
                            System.out.print("Masukkan kolom: ");
                            kolom = sc.nextInt();
                            sc.nextLine();
    
                            if (baris < 1 || baris > penonton.length || kolom < 1 || kolom > penonton[0].length) {
                                System.out.println("Kursi tidak tersedia! Baris 1-" + penonton.length + ", kolom 1-" + penonton[0].length);
                            } else if (penonton[baris - 1][kolom - 1] != null) {
                                System.out.println("Kursi sudah terisi oleh " + penonton[baris - 1][kolom - 1] + ". Pilih kursi lainnya!");
                            } else {
                                break;
                            }
                        }

                        penonton[baris-1][kolom-1] = nama;
                        
                        System.out.print("Input penonton lainnya? (y/n): ");
                        next = sc.nextLine();

                        if (next.equalsIgnoreCase("n")) {
                            break;
                        }
                    }
                    break;

                    case 2:
                        System.out.println("\nDaftar Penonton: ");
                        for (int i = 0; i < penonton.length; i++) {
                            for (int j = 0; j < penonton[i].length; j++) {
                                String bintang = (penonton[i][j] == null) ? "***" : penonton[i][j];
                                System.out.print(bintang + "\t");
                            }
                            System.out.println();
                        }
                        break;
                    
                        case 3: 
                        System.out.println("Terima Kasih");
                        break;
            
                default:
                    System.out.println("Menu tidak valid!");
            }
        } while (menu != 3);

        sc.close();
    }
}
