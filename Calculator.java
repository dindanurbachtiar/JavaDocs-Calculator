/**
 * Kelas Calculator digunakan untuk melakukan operasi aritmetika dasar
 * seperti penjumlahan, pengurangan, perkalian, dan pembagian.
 * 
 * <p>Contoh penggunaan:
 * <pre>
 * Calculator calc = new Calculator();
 * System.out.println(calc.add(5, 3)); // Output: 8
 * </pre>
 * /
 * 
 * @author Dinda
 * @version 1.0
 * @since 2025
 */
public class Calculator {

    /**
     * Menjumlahkan dua bilangan.
     * @param a bilangan pertama
     * @param b bilangan kedua
     * @return hasil penjumlahan a + b
     */
    public double add(double a, double b) {
        return a + b;
    }

    /**
     * Mengurangkan dua bilangan.
     * @param a bilangan pertama
     * @param b bilangan kedua
     * @return hasil pengurangan a - b
     */
    public double subtract(double a, double b) {
        return a - b;
    }

    /**
     * Mengalikan dua bilangan.
     * @param a bilangan pertama
     * @param b bilangan kedua
     * @return hasil perkalian a * b
     */
    public double multiply(double a, double b) {
        return a * b;
    }

    /**
     * Membagi dua bilangan.
     * @param a pembilang
     * @param b penyebut
     * @return hasil pembagian a / b
     * @throws ArithmeticException jika b = 0
     */
    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Tidak dapat membagi dengan nol!");
        }
        return a / b;
    }

    /**
     * Metode utama untuk menjalankan program kalkulator sederhana.
     * @param args argumen baris perintah
     */
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println("Penjumlahan: " + calc.add(56, 7));
        System.out.println("Pengurangan: " + calc.subtract(50, 5));
        System.out.println("Perkalian: " + calc.multiply(9, 9));
        System.out.println("Pembagian: " + calc.divide(45, 5));
    }
}
