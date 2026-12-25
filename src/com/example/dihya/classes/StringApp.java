package com.example.dihya.classes;

import java.util.Locale;

public class StringApp {
    static void main(String[] args) {
        /// String
        // String merupakan salah satu tipe data yang ada di Java.
        // Ia pada dasarnya adalah object, yang memiliki representasi kelas.
        // Ada banyak sekali method yang ada di dalam String, kita bisa baca satu per satu ...
        // Dalam dokumentasi yang di terbitkan oleh Oracle.

        // Seperti yang sudah disebutkan sebelumnya, ada banyak sekali method String yang bisa digunakan,
        // Namun untuk sekarang, kita akan menggunakan beberapa saja.

        String name = "Dihya Qalby";
        System.out.println(name);

        // Untuk membuat sebuah Lowercase (tak ada huruf kapital, huruf kecil semua),
        // kita bisa menggunakan .toLowerCase();
        String nameInLowerCase = name.toLowerCase();
        System.out.println(nameInLowerCase); // output: dihya qalby

        // Untuk sebaliknya, kita bisa membuat sebuah uppercase (huruf kapital semua),
        // bisa menggunakan .toUpperCase();
        String nameinUpperCase = name.toUpperCase();
        System.out.println(nameinUpperCase); // output: DIHYA QALBY

        // Kita juga bisa mencari seberapa panjang karakter dari sebuah variabel
        // dengan menggunakan .length() -> yang akan menampilkan angka.
        // Biasanya ini digunakan dalam validasi password, jika length nya kurang, maka password ...
        // tidak akan di sahkan.
        System.out.println(name.length()); // output: 11

        // Kita juga bisa mencari karakter apa yang ada di urutan yang kita inginkan.
        // Dengan cara menggunakan .charAt()
        System.out.println(name.charAt(0)); // output: D

        // Kita juga bisa melakukan pencarian yang dimulai dari (.startsWith()), maupun diakhiri dari (.endsWith())
        // Keduanya akan menghasilkan output boolean -> true or false.
        System.out.println(name.startsWith("Dihya")); // output: true

        // Kalau false
        System.out.println(name.endsWith("Bambang")); // output: false

        // Kita juga bisa membagi String menjadi beberapa bagian dengan .split()
        // contoh:
        String[] names = name.split(" ");
//        System.out.println(names); // Akan menampilkan hex code.
        // cara agar tidak tampil hex code, bisa dilakukan dengan perulangan for

        for (var character : names) {
            System.out.println(character);
        }

        // Dan masih banyak yang lainnya, sekali lagi ini bisa dibaca di dokumentasi untuk lebih lengkapnya.
    }
}
