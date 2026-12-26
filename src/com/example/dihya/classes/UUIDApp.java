package com.example.dihya.classes;

import java.util.UUID;

public class UUIDApp {
    static void main(String[] args) {
        /// UUID Standard Classes
        // Pada sebuah data (maupun database), tentu kita membutuhkan sebuah key yang unique, agar tidak ...
        // mudah di tebak. Hal ini yang dinamakan UUID -> Universally Unique Identifier.
        // Java mempunyai class UUID yang memudahkan developer agar bisa mencetak sebuah kode unique ...
        // khususnya untuk primary key.

        for (int i = 0; i <= 100; i++) {
            UUID uuidCode = UUID.randomUUID(); // Declare UUID dengan .randomUUID()
            String uuidToString = uuidCode.toString(); // Mengubah format UUID menjadi string
            System.out.println(uuidToString); // Akan menampilkan 100 UUID.
            // UUID tidak mungkin sama. Perbandingannya 1 banding 5.3 undellicion. (36 digit angka dibelakang)
        }
    }
}
