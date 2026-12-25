package com.example.dihya.classes;

public class MathApp {
    static void main(String[] args) {
        /// Math Standard Classes
        // Siapa sangka? Java ternyata punya class bawaan, yaitu class Math!
        // Math dapat memudahkan programmer untuk membangun sebuah aplikasi berlandaskan rumus matematika.
        // Banyak sekali method yang ada di class Math ini, seperti .abs(), .PI, .max(), .min(), dll.

        // Contoh
        int a = 5;
        int b = 10;

        // Math.min()
        var min = Math.min(a, b);
        System.out.println("Nilai terkecil antara " + a + " dan " + b + " adalah: " + min);

        // Math.max()
        var max = Math.max(a, b);
        System.out.println("Nilai terbesar antara " + a + " dan " + b + " adalah: " + max);

        // Math.PI
        System.out.println(Math.PI);

        // Dan masih banyak lagi yang bisa di eksplor!
    }
}
