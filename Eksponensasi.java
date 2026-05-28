package eksponensasi;
import java.util.Scanner;

public class Eksponensasi {

    public static void main(String[] args) {
        /* * === PENJELASAN UTAMA ALUR PROGRAM ===
         * - Scanner            : Mengambil input data (basis, pangkat dalam, pangkat luar) dari keyboard.
         * - Rumus Eksponen     : Menghitung matematika perpangkatan bertingkat dengan format (b^d)^l.
         * - Tahap 1 (b^d)      : Memanggil fungsi pangkat untuk menghitung Basis dipangkatkan Pangkat Dalam.
         * - Tahap 2 (Hasil^l)  : Mempangkatkan kembali hasil Tahap 1 dengan Pangkat Luar untuk hasil akhir.
         * - Fungsi pangkat()   : Method kustom untuk memproses perkalian berulang menggunakan perulangan (for-loop).
         */

        Scanner input = new Scanner(System.in);

        System.out.println("PROGRAM EKSPONENSASI");
        System.out.print("MASUKKAN BASIS: ");
        int b = input.nextInt();

        System.out.print("MASUKKAN PANGKAT DALAM: ");
        int d = input.nextInt();

        System.out.print("MASUKKAN PANGKAT LUAR: ");
        int l = input.nextInt();

        int hasilPangkatDalam = pangkat(b, d);
        int hasilAkhir = pangkat(hasilPangkatDalam, l);

        System.out.println("HASIL EKSPONENSASI: " + hasilAkhir);
    }

    public static int pangkat(int base, int power) {
        int hasil = 1;
        for (int i = 0; i < power; i++) {
            hasil *= base;
        }
        return hasil;
    }
}