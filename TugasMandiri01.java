import java.util.Scanner;

public class TugasMandiri01 {
    public static void main(String[] args) {
        final int JUMLAH_RESPONDEN = 10, JUMLAH_PERTANYAAN = 6;

        Scanner sc = new Scanner(System.in);

        int nilai;
        int[][] survei = new int[JUMLAH_RESPONDEN][JUMLAH_PERTANYAAN];
        double rataResponden, rataPertanyaan, rataKeseluruhan, totalKeseluruhan = 0;

        System.out.println("NILAI YANG DIMASUKKAN HANYA 1-5");

        for (int i = 0; i < survei.length; i++) {
            System.out.println("\nResponden ke-" + (i + 1));
            double totalResponden = 0;

            for (int j = 0; j < survei[i].length; j++) {
                do {
                    System.out.print("Masukkan nilai untuk pertanyaan ke-" + (j + 1) + ": ");
                    nilai = sc.nextInt();

                    if (nilai < 1 || nilai > 5) {
                        System.out.println("Nilai tidak valid! Masukkan ulang!");
                    }
                } while (nilai < 1 || nilai > 5);

                survei[i][j] = nilai;
                totalResponden += nilai;
            }

            rataResponden = totalResponden / survei[i].length;
            System.out.println("Rata-rata responden ke-" + (i + 1) + ": " + rataResponden);
        }

        System.out.println();

        for (int j = 0; j < survei[0].length; j++) {
            double totalPertanyaan = 0;

            for (int i = 0; i < survei.length; i++) {
                totalPertanyaan += survei[i][j];
            }

            rataPertanyaan = totalPertanyaan / survei.length;
            System.out.println("Rata-rata pertanyaan ke-" + (j + 1) + ": " + rataPertanyaan);
            totalKeseluruhan += totalPertanyaan;
        }
        System.out.println();

        rataKeseluruhan = totalKeseluruhan / (survei.length * survei[0].length);
        System.out.println("Rata-rata keseluruhan: " + rataKeseluruhan);

        sc.close();
    }
}