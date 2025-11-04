import java.util.Scanner;

public class VolumeTabung {
    
    // Fungsi untuk menghitung volume tabung
    public static double hitungVolume(double jariJari, double tinggi) {
        double volume = Math.PI * jariJari * jariJari * tinggi;
        return volume;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jari-jari tabung (cm): ");
        double r = input.nextDouble();

        System.out.print("Masukkan tinggi tabung (cm): ");
        double t = input.nextDouble();

        double hasil = hitungVolume(r, t);

        // Menampilkan hasil dengan 2 angka di belakang koma
        System.out.printf("Volume tabung adalah: %.2f cm³%n", hasil);

        input.close();
    }
}
