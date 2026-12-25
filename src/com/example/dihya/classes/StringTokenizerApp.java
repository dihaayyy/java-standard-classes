package com.example.dihya.classes;

import java.util.StringTokenizer;

public class StringTokenizerApp {
    static void main(String[] args) {
        /// String Tokenizer
        // Gimana sih caranya, kalau kita ingin memecah isi field kita, menjadi sebuah token?
        // Jawabannya ada 2: yaitu .split(), dan StringTokenizer.
        // Namun, .split() jika digunakan ke data yang banyak, maka akan menyebabkan memori ...
        // menjadi boros. Sehingga .split() sangat tidak direkomendasikan karena memakan memori yang banyak.

        // Solusi dari permasalahan ini adalah dengan String Tokenizer.
        // String tokenizer itu lebih hemat memori dibanding .split().
        // Harus kita inisialisasi dulu

        String value = "Dihya Qalby";

        StringTokenizer tokenizer = new StringTokenizer(value, " "); // isi params: variabel (field), dan delimiter (pemisah)

        // Untuk memunculkannya, kita bisa melakukan for looping.
        while (tokenizer.hasMoreTokens()) {
            String result = tokenizer.nextToken(); // menyimpan isi field yang sudah di nextToken() ke field result.
            System.out.println(result);
            /*
            Output:
            Dihya
            Qalby
            * */
        }
    }
}
