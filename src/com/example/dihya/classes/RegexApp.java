package com.example.dihya.classes;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexApp {
    static void main(String[] args) {
        /// Regular Expression Standard Classes
        // Regular Expression - atau disingkat Regex - adalah cara untuk melakukan sebuah pencarian dalam ...
        // pemrograman. Kita mungkin sudah terbiasa dengan .find(). Namun akan lebih advanced lagi kalau ...
        // Kita menggunakan Regex. Karena kita bisa menyetting filternya, apa saja yang kita mau.
        // Java sendiri sudah ada package Regex. Dan dalam Java, ada 2 method untuk Regex ini:
        /*
        1. Pattern -> Representasi hasil kompilasi dari pola regex yang sudah dibuat,
        2. Matcher -> Engine untuk melakukan pencarian dari pattern yang sudah dibuat.
        * */
        // Regex nih sangat kaya dan beragam! jadi bisa kita setting apa aja, semau kita.

        String thing = "cat banana apple sofa dog java market code rhythm test string fly stand camera ";

        // Kita deklarasi Pattern untuk menentukan filter yang kita inginkan
        Pattern pattern = Pattern.compile("[a-zA-z]*[a][a-zA-Z]*");
        // Maksud: huruf kapital dan huruf kecil, ditengah2 nya ada "a".

        // Deklarasi matcher
        Matcher matcher = pattern.matcher(thing);

        // pattern.matcher itu outputnya Boolean -> true or false.
        // Jadi kita buat while loop saja.
        while (matcher.find()) {
            String grouped = matcher.group();
            System.out.println(grouped);
            /* output:
            cat
            banana
            apple
            sofa
            java
            market
            stand
            camera
             */

            // Untuk lebih detailnya kita bisa buka dokumentasi Regex! di docs.oracle.
        }
    }
}
