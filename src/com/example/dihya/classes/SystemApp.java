package com.example.dihya.classes;

public class SystemApp {
    static void main(String[] args) {
        /// System Standard Classes
        // System merupakan kelas statis yang ada di Java.
        // Contoh penggunaannya - seperti untuk mencetak output, kita menggunakan ...
        // --System--.out.println().

        // Selain out, masih banyak lagi.
        // Contoh

        System.out.println(System.nanoTime()); // Menampilkan Nano Time pada saat ini
        System.out.println(System.currentTimeMillis()); // Menampilkan Milisekond pada saat ini

        // Bisa juga untuk menampilkan environment variables
//        System.out.println(System.getenv());

        // Kita juga bisa Menjalankan Java Garbage Collector
        System.gc(); // Menjalankan di background

        // Atau bisa juga menghentikan program
        System.exit(99); // Process finished with exit code 99

        // Kita coba lagi
        System.out.println("Haloow"); // tidak akan ter output karena sudah ada System.exit
    }
}
