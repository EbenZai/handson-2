package Taks2;

import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== KALKULATOR SEDERHANA ===");

        // Input dua angka
        System.out.print("Masukkan angka pertama: ");
        double angka1 = scanner.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double angka2 = scanner.nextDouble();

        // Hitung dan tampilkan hasil operasi matematika
        // TODO: Implementasikan operasi berikut:
        double Penjumlahan = angka1 + angka2;
        double Pengurangan = angka1 - angka2;
        double Perkalian = angka1 * angka2;
        double Pembagian = angka1 / angka2;
        double Modulus = angka1 % angka2;

        // Tampilkan hasil dengan format yang rapi
        System.out.println("\\n=== HASIL PERHITUNGAN ===");
        System.out.println("hasil penjumlahan = " + angka1 +"+"+ angka2 +"="+ Penjumlahan);
        System.out.println("hasil pengurangan = " + angka1 +"-"+ angka2 +"="+ Pengurangan);
        System.out.println("hasil perkalian = " + angka1 +"X"+angka2 +"="+Perkalian);
        System.out.println("hasil pembagian = " + angka1+"/"+angka2 +"="+ Pembagian);
        System.out.println("hasil modulus  = " + angka1 +"mod" +angka2 +"="+ Modulus);
        scanner.close();
    }
}

