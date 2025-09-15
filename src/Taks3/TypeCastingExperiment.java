package Taks3;
public class TypeCastingExperiment {
    public static void main(String[] args) {
        System.out.println("=== EKSPERIMEN TYPE CASTING ===");

        // 1. Implicit Casting (Widening)
        int intValue = 100;
        long longValue = intValue; // Automatic conversion
        double doubleValue = longValue; // Automatic conversion

        System.out.println("Implicit Casting:");
        System.out.println("int: " + intValue + " -> long: " + longValue + " -> double: " + doubleValue);

        // 2. Explicit Casting (Narrowing) - Tanpa Data Loss
        double preciseValue = 123.0;
        int convertedInt = (int) preciseValue;

        System.out.println("\\nExplicit Casting (no data loss):");
        System.out.println("double: " + preciseValue + " -> int: " + convertedInt);

        // 3. Explicit Casting - Dengan Data Loss
        double decimalValue = 123.789;
        int truncatedInt = (int) decimalValue;

        System.out.println("\\nExplicit Casting (with data loss):");
        System.out.println("double: " + decimalValue + " -> int: " + truncatedInt);

        // 4. Overflow Example
        int largeInt = 300;
        byte overflowByte = (byte) largeInt;

        System.out.println("\\nOverflow Example:");
        System.out.println("int: " + largeInt + " -> byte: " + overflowByte);


        float nilaifloat = 123.456f;
        int nilaiInt = (int) nilaifloat;
        System.out.println("convert float ke integer:");
        System.out.println("float: " + nilaifloat + " -> int: " + nilaiInt);


        long nilaiLong = 123456789;
        int nilaiInt2 = (int) nilaiLong;
        System.out.println("Convert long ke int:");
        System.out.println("long: " + nilaiLong + " -> int: " + nilaiInt2);


        double nilaidouble = 3.63;
        float nilaifloat2 = (float) nilaidouble;
        System.out.println("Convert double ke float:");
        System.out.println("double: " + nilaidouble + " -> float: " + nilaifloat2);






        // TODO: Eksperimen dengan kasus-kasus berikut:
        // - Convert long ke int dengan nilai besar
        // - Convert float ke int
        // - Convert double ke float
        // Analisis kapan terjadi data loss dan kapan tidak
    }
}
