package com.example.dihya.classes;

import java.util.StringJoiner;

public class StringJoinerApp {
    static void main(String[] args) {
        /// StringJoiner
        // Kita mungkin tau bahwa kita bisa menambahkan beberapa variabel ke dalam 1 bagian yang sama.
        // Bisa jadi seperti ini:
        String name1 = "Dihya";
        String name2 = "Qalby";
        String name3 = "Dihya Qalby";
        System.out.println("[" + name1 + ", " + name2 + ", " + name3 + "]");

        // Namun cara tradisional seperti ini, seringkali tidak efektif, terutama kalau kita ...
        // membutuhkan kompleksitas waktu yang cepat -> agar aplikasi tidak lag.
        // Solusinya adalah -> kita bisa menggunakan StringJoiner.

        // StringJoiner adalah sebuah cara untuk menggabungkan beberapa string, tanpa harus perlu ...
        // menggunakan metode primitif.
        // StringJoiner memiliki beberapa parameter yang harus diisi, yaitu:
        // 1. Delimiter (Pemisah),
        // 2. Prefix (Pembatas awal),
        // 3. Suffix (Pembatas Akhir)
        StringJoiner stringJoiner = new StringJoiner(", ", "[", "]");
        // delimiter, prefix, dan suffix bisa diganti sesuai dengan kehendak developer.

        // Kita bisa menambahkan string kedalam Stringjoiner dengan function (method) .add().
        stringJoiner.add("Dihya");
        stringJoiner.add("Qalby");
        stringJoiner.add("Dihya Qalby");

        // Kemudian kita bisa menjadikannya sebuah String terlebih dahulu -> agar tidak keluar hex code ...
        // dengan menggunakan .toString()
        var joiner = stringJoiner.toString();
        System.out.println(joiner); // output: [Dihya, Qalby, Dihya Qalby]

        // Kita juga bisa menggunakan method method lainnya seperti .length(), .toLowercase(), .toUppercase(), dll.
        System.out.println(joiner.length());

    }
}
