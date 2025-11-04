import java.util.Scanner;

public class BiayaPengiriman {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input data
        System.out.print("Masukkan berat paket (kg): ");
        double berat = input.nextDouble();

        System.out.print("Masukkan jarak tempuh (km): ");
        double jarak = input.nextDouble();

        System.out.print("Masukkan volume paket (cm^3): ");
        double volume = input.nextDouble();

        double biayaPerKg;
        double biayaVolume = 0;
        double totalBiaya;

        // Menentukan biaya per kg berdasarkan jarak
        if (jarak <= 10) {
            biayaPerKg = 4250;
        } else {
            biayaPerKg = 6000;
        }

        // Menambahkan biaya tambahan jika volume melebihi 100 cm^3
        if (volume > 100) {
            biayaVolume = 50000;
        }

        // Hitung total biaya
        totalBiaya = (berat * biayaPerKg) + biayaVolume;

        // Output hasil
        System.out.println("\n=== Rincian Biaya Pengiriman ===");
        System.out.println("Berat paket: " + berat + " kg");
        System.out.println("Jarak tempuh: " + jarak + " km");
        System.out.println("Volume paket: " + volume + " cm^3");
        System.out.println("Biaya per kg: Rp " + biayaPerKg);
        System.out.println("Biaya tambahan volume: Rp " + biayaVolume);
        System.out.println("Total biaya pengiriman: Rp " + totalBiaya);

        input.close();
    }
}
