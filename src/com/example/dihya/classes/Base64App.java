package com.example.dihya.classes;

import java.util.Base64;

public class Base64App {
    static void main(String[] args) {
        /// Base-64 Standard Classes
        // Base64 merupakan teknik encoding yang bisa digunakan untuk mengubah binary menjadi data yang aman.
        // *Aman disini bukan dalam segi security, namun untuk menghindarkan dari kesalahan parsing.
        // Base64 juga ada di Java, dimulai dari versi Java 8.

        String test = "Belajar() Pemrograman() Java()";

        // Untuk melakukan encoding, kita bisa menggunakan code seperti ini:
        String encoded = Base64.getEncoder().encodeToString(test.getBytes());
        // Defaultnya adalah bytes, jadi kita harus mengkonversi ke Bytes terlebih dahulu.
        System.out.println(encoded);

        // Bagaimana kalau kita mau decode?
        byte[] decoded = Base64.getDecoder().decode(encoded);
        // Ingat: Default dari decoded itu adalah Byte, kita harus mengubahnya ke Byte terlebih dahulu.

        // Kita juga bisa konversi ke String
        String converted = new String(decoded);
        System.out.println(converted);

    }
}
