package Taks3;

public class DataLossStudy {
    public static void main(String[] args) {
        System.out.println("=== STUDI KASUS DATA LOSS ===");

        // Kasus 1: Sistem Penilaian
        System.out.println("1. Sistem Penilaian:");
        double nilaiAsli = 87.65;
        int nilaiHuruf = (int) nilaiAsli; // Data loss!

        System.out.println("Nilai asli: " + nilaiAsli);
        System.out.println("Nilai setelah casting ke int: " + nilaiHuruf);
        System.out.println("Data yang hilang: " + (nilaiAsli - nilaiHuruf));

        // Kasus 2: Populasi Negara
        System.out.println("\\n2. Data Populasi:");
        long populasiIndonesia = 273_523_615L; // 273 juta+
        int populasiInt = (int) populasiIndonesia; // Overflow!

        System.out.println("Populasi asli (long): " + populasiIndonesia);
        System.out.println("Populasi setelah casting ke int: " + populasiInt);

        // TODO: Buat 3 skenario lagi yang mendemonstrasikan data loss:
        // - Konversi mata uang (rupiah ke dollar dengan presisi)
        // - Pengukuran jarak GPS
        // - Perhitungan waktu dengan milidetik

        System.out.println("Konversi mata uang:");
        double nilairupiah = 15_750.75;
        double kursUSD =15_234.50;
        double dollarPrecise = nilairupiah / kursUSD;
        float dollarFloat = (float) dollarPrecise;
        System.out.println("Rupiah: Rp " + nilairupiah);
        System.out.println("Kurs: 1 USD = Rp " + kursUSD);
        System.out.println("Dollar (double) : $" + dollarPrecise);
        System.out.println ("Dollar (float) : $" + dollarFloat);
        System.out.println(" Data yang hilang: " + (dollarPrecise - dollarFloat));

        System.out.println( "Pengukuran jarak gps: ");
        double GPSjarak = 98765.4321987656;
        float jarakfloat = (float) GPSjarak;

        System.out.println("Jarak asli :" + GPSjarak + "meter");
        System.out.println("Jarak setelah casting ke float: " + jarakfloat + "meter");
        System.out.println("Data yang hilang: " + (GPSjarak - jarakfloat) + "meter");

        System.out.println("perhitungan wakatu dengan milidetik:");
        long milidetiktotal = 123456789l;
        int milidetikInt = (int) milidetiktotal;
        System.out.println("total milidetik : " + milidetiktotal);
        System.out.println(" setelah casting ke int: " + milidetikInt);
        System.out.println(" data yang hilang : " + (milidetiktotal - milidetikInt) + " milidetik");

    }
}

