package com.example.dihya.classes;

import java.io.*;
import java.util.Properties;

public class PropertiesApp {
    static void main(String[] args) {
        /// Properties Standard Classes
        // Properties adalah file yang berisi key value, yg dipisah dengan 'sama dengan' (=).
        // Properties juga ada di Java, dan jadi tempat penyimpanan konfigurasi file.
        // Jadi, properties dapat digunakan untuk konfigurasi aplikasi.

        // Properties class adalah class yang bisa memanggil, ataupun membuat file properties baru.

        // Kita bisa declare object dari Properties terlebih dahulu.
        Properties properties = new Properties();

        // Jangan lupa pakai Try - Catch, karena akan ada beberapa error
        try {
            properties.load(new FileInputStream("application.properties"));

            System.out.println(properties.getProperty("database.host"));
            System.out.println(properties.getProperty("database.port"));
            System.out.println(properties.getProperty("database.username"));
            System.out.println(properties.getProperty("database.password"));

        } catch (FileNotFoundException exception) {
            System.out.println("File not found!");
        } catch (IOException exception) {
            System.out.println("Invalid input and output.");
        }

        // Kita juga bisa membuat file .properties. Kita declare dulu objectnya.
        Properties properties1 = new Properties();

        // Kita bisa pakai method .put() untuk menambahkan ke file properties.
        properties1.put("name.first", "Jakob");
        properties1.put("name.last", "Blazczyskowski");
        properties1.put("club.name", "Borussia Dortmund");
        properties1.put("club.origin", "Dortmund, Westphalia, Germany");
        properties1.put("club.league", "Deutsche Bundesliga");

        // Kita bisa menyimpannya dengan method .store()

        try {
            properties1.store(new FileOutputStream("player.properties"), "");
        } catch (FileNotFoundException exception) {
            System.out.println("File Not Found");
        } catch (IOException exception) {
            System.out.println("Sorry, there are no inputs and outputs!");
        }
    }
}
