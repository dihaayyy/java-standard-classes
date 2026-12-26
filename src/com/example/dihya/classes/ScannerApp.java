package com.example.dihya.classes;

import java.util.Scanner;

public class ScannerApp {
    static void main(String[] args) {
        /// Scanner - Java Standard Classes
        // Apakah Java bisa menyuruh user atau programmer untuk menginputkan data di terminal?
        // Tentu saja, bisa!
        // Tidak seperti bahasa program lain, Java punya class tersendiri untuk menghandle Input/Output.
        // Kelas itu diberi nama Scanner.

        // Scanner memiliki berbagai macam method:
        // nextInt() untuk Integer,
        // nextLine() untuk String,
        // nextBoolean() untuk Boolean,
        // dan lain lain.

        Scanner scanner = new Scanner(System.in); // Deklarasi objeknya -> System.in untuk InputStream

        // Contoh
        System.out.print("Masukkan nama anda: ");
        String name = scanner.nextLine();

        // Untuk Integer
        System.out.print("Masukkan Umur: ");
        int age = scanner.nextInt();

        System.out.println("Nama anda: " + name);
        System.out.println("Umur anda: " + age);

    }
}
