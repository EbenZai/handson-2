package Taks2;
public class DataTypeLimits {
    public static void main(String[] args) {
        // Eksplorasi batas nilai untuk setiap tipe data
        System.out.println("=== BATAS NILAI TIPE DATA ===");

        // Byte
        byte minByte = Byte.MIN_VALUE;
        byte maxByte = Byte.MAX_VALUE;
        System.out.println("Byte - Min: " + minByte + ", Max: " + maxByte);

        short minshort = Short.MIN_VALUE;
        short maxshort = Short.MAX_VALUE;
        System.out.println("short - Min: " + minshort + ", Max: " + maxshort);


        int minint = Integer.MIN_VALUE;
        int maxint = Integer.MAX_VALUE;
        System.out.println("int - Min: " + minint + ", Max: " + maxint);

        long minlong = Long.MIN_VALUE;
        long maxlong = Long.MAX_VALUE;
        System.out.println("long - Min: " + minlong + ", Max: " + maxlong);

        float minfloat = Float.MIN_VALUE;
        float maxfloat = Float.MAX_VALUE;
        System.out.println("float - Min: " + minfloat + ", Max: " + maxfloat);

        double mindouble = Double.MIN_VALUE;
        double maxdouble = Double.MAX_VALUE;
        System.out.println("double - Min: " + mindouble + ", Max: " + maxdouble);

        // TODO: Lakukan hal yang sama untuk short, int, long, float, double
        // Gunakan .MIN_VALUE dan .MAX_VALUE untuk setiap tipe
//eben manis
        // Eksperimen: Coba assign nilai di luar batas
        //byte testByte = 300; // Uncomment dan lihat apa yang terjadi

        // Test dengan operasi yang menyebabkan overflow
        byte result = (byte)(maxByte + 1);
        System.out.println("Overflow byte: " + maxByte + " + 1 = " + result);
    }
}
