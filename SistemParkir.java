import java.util.Scanner;

public class SistemParkir {

    static class Kendaraan {
        String platNomor;
        String tipe;
        boolean valet;
        int jamMasuk;
        int menitMasuk;

        Kendaraan(String platNomor, String tipe, boolean valet, int jamMasuk, int menitMasuk) {
            this.platNomor  = platNomor;
            this.tipe       = tipe;
            this.valet      = valet;
            this.jamMasuk   = jamMasuk;
            this.menitMasuk = menitMasuk;
        }
    }

    static class Transaksi {
        Kendaraan kendaraan;
        int jamKeluar;
        int menitKeluar;

        Transaksi(Kendaraan kendaraan, int jamKeluar, int menitKeluar) {
            this.kendaraan   = kendaraan;
            this.jamKeluar   = jamKeluar;
            this.menitKeluar = menitKeluar;
        }

        int hitungDurasi() {
            int masuk   = kendaraan.jamMasuk * 60 + kendaraan.menitMasuk;
            int keluar  = jamKeluar * 60 + menitKeluar;
            int selisih = keluar - masuk;
            return selisih <= 0 ? 1 : selisih;
        }

        int hitungBiaya() {
            int durasiJam = (int) Math.ceil(hitungDurasi() / 60.0);
            if (durasiJam == 0) durasiJam = 1;

            int tarifPerJam, tarifValet;

            if (kendaraan.tipe.equals("Motor")) {
                tarifPerJam = 3000;
                tarifValet  = 10000;
            } else if (kendaraan.tipe.equals("Mobil")) {
                tarifPerJam = 5000;
                tarifValet  = 20000;
            } else {
                tarifPerJam = 10000;
                tarifValet  = 35000;
            }

            int total = durasiJam * tarifPerJam;
            if (kendaraan.valet) total += tarifValet;
            return total;
        }

        void cetakStruk() {
            int durasi = hitungDurasi();
            int jam    = durasi / 60;
            int menit  = durasi % 60;

            System.out.println("\n==============================");
            System.out.println("       STRUK PARKIR MALL      ");
            System.out.println("==============================");
            System.out.println("Plat Nomor : " + kendaraan.platNomor);
            System.out.println("Tipe       : " + kendaraan.tipe);
            System.out.println("Valet      : " + (kendaraan.valet ? "Ya" : "Tidak"));
            System.out.println("Jam Masuk  : " + String.format("%02d:%02d", kendaraan.jamMasuk, kendaraan.menitMasuk));
            System.out.println("Jam Keluar : " + String.format("%02d:%02d", jamKeluar, menitKeluar));
            System.out.println("Durasi     : " + jam + " jam " + menit + " menit");
            System.out.println("------------------------------");
            System.out.println("TOTAL BAYAR: Rp " + hitungBiaya());
            System.out.println("==============================\n");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("==============================");
        System.out.println("      SISTEM PARKIR MALL      ");
        System.out.println("==============================");

        System.out.print("Plat Nomor           : ");
        String plat = input.next().toUpperCase();

        System.out.println("Tipe Kendaraan:");
        System.out.println("  1. Motor");
        System.out.println("  2. Mobil");
        System.out.println("  3. Truck");
        System.out.print("Pilih (1/2/3)        : ");
        int pilihanTipe = input.nextInt();
        String tipe;
        if      (pilihanTipe == 1) tipe = "Motor";
        else if (pilihanTipe == 2) tipe = "Mobil";
        else                       tipe = "Truck";

        System.out.print("Valet? (1=Ya/2=Tidak): ");
        boolean valet = (input.nextInt() == 1);

        System.out.print("Jam Masuk            : ");
        int jamMasuk = input.nextInt();
        System.out.print("Menit Masuk          : ");
        int menitMasuk = input.nextInt();

        System.out.print("Jam Keluar           : ");
        int jamKeluar = input.nextInt();
        System.out.print("Menit Keluar         : ");
        int menitKeluar = input.nextInt();

        Kendaraan kendaraan = new Kendaraan(plat, tipe, valet, jamMasuk, menitMasuk);
        Transaksi transaksi = new Transaksi(kendaraan, jamKeluar, menitKeluar);
        transaksi.cetakStruk();

        input.close();
    }
}