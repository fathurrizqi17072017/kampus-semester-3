import java.util.Scanner;

public class HitungPersegiPanjang {
    public static void main(String[] args) {
        // Membuat objek Scanner untuk membaca input dari keyboard
        Scanner input = new Scanner(System.in);

        System.out.println("=== Program Hitung Persegi Panjang ===");

        // Meminta input panjang
        System.out.print("Masukkan panjang: ");
        double panjang = input.nextDouble();

        // Meminta input lebar
        System.out.print("Masukkan lebar: ");
        double lebar = input.nextDouble();

        // Menghitung luas dan keliling
        double luas = panjang * lebar;
        double keliling = 2 * (panjang + lebar);

        // Menampilkan hasil
        System.out.println("\n--- Hasil Perhitungan ---");
        System.out.println("Luas     : " + luas);
        System.out.println("Keliling : " + keliling);

        // Menutup scanner
        input.close();
    }
}
