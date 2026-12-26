package com.example.dihya.classes;

import java.util.Random;

public class RandomApp {
    static void main(String[] args) {
        /// Random Standard Classes
        // Random classes merupakan sebuah standard class dari Java yang bisa membuat output random.
        // Ini bisa apa saja (Int, Boolean, Double, dll).
        // kita harus deklarasi objeknya dulu

        Random random = new Random();

        for (int i = 0; i < 100; i++) {
            // Bisa pakai nextInt kalau random.
            int angka = random.nextInt(1000);
            System.out.println(angka); // Akan menampilkan angka random 1-1000 dalam 100 baris.
        }
    }
}
