import java.util.Scanner;;

public class BioskopWithScanner01 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int baris, kolom, menu;
        String nama, pilihan, penonton[][] = new String[4][2];

            System.out.print("===DAFTAR MENU===\n");
            System.out.println("1. Input data penonton\n2. Tampilkan data penonton\n3. Exit");

        while (true) {

            do {
                System.out.print("\nMasukkan menu: ");
                menu = sc.nextInt();

                if (menu < 1 || menu > 3) {
                    System.out.println("Input tidak valid!");
                }

                System.out.println();
            } while (menu !=1 && menu !=2 && menu !=3);

            if (menu == 1) {
                sc.nextLine();

                System.out.println("Baris tersedia: 4 | Kolom tersedia: 2");

                while (true) {
                    System.out.print("Masukkan nama: ");
                    nama = sc.nextLine();
                    
                    boolean valid;
                    do {
                        valid = true;
                        System.out.print("Masukkan baris: ");
                        baris = sc.nextInt();
                        System.out.print("Masukkan kolom: ");
                        kolom = sc.nextInt();

                        sc.nextLine();

                        if (baris < 1 || baris > penonton.length) {
                            System.out.println("Baris tidak tersedia!");
                            valid = false;
                        } else if (kolom < 1 || kolom > penonton[baris - 1].length) {
                            System.out.println("Kolom tidak tersedia!");
                            valid = false;
                        } else if (penonton[baris - 1][kolom - 1] != null) {
                            System.out.println("Kursi sudah terisi! Silahkan ambil slot lain.");
                            valid = false;
                        }
                    } while(!valid);

                    penonton[baris - 1][kolom - 1] = nama;

                    System.out.print("Input penonton lainnya? (y/n): ");
                    pilihan = sc.nextLine();

                    if (!pilihan.equalsIgnoreCase("y")) {
                        break;
                    }
                }
            } else if (menu == 2) {
                System.out.println("===DATA PENONTON===");

                for (int i = 0; i < penonton.length; i++) {
                    for (int j = 0; j < penonton[i].length; j++) {
                        if (penonton[i][j] == null) {
                            System.out.println("Penonton pada baris ke-" + (i + 1) + " kolom ke-" + (j + 1) + ": ***");
                        } else {
                            System.out.println("Penonton pada baris ke-" + (i + 1) + " kolom ke-" + (j + 1) + ": " + penonton[i][j]);
                        }
                    }
                }
            } else if (menu == 3) {
                System.out.println("Exit program.\n");
                break;
            }
        }

        sc.close();

    }
}
