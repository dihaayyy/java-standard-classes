package com.example.dihya.classes;

import java.util.Calendar;
import java.util.Date;

public class DateApp {
    static void main(String[] args) {
        /// Date and Calendar Standard Classes
        // Setiap bahasa pemrograman pasti mempunyai sebuah method yang dapat mengambil waktu.
        // Begitupun dengan Java. Java punya Class seperti Date and Calendar.
        // Namun, kelas Date, itu kebanyakan sudah Deprecated, atau sudah usang.
        // Hal ini membuat ketika kita ingin memanipulasi data, kita dapat mengkombinasikannya ...
        // dengan Class Calendar.
        // Simplenya: Date itu mengambil waktu, Calendar memanipulasinya.
        // Versi baru, itu ada pada Date & Time.

        Date tanggal = new Date();
        System.out.println(tanggal); // Output: Hari, Tanggal, Jam, Tahun hari ini.

        // Untuk calendar, deklarasinya adalah sebagai berikut
        Calendar calendar = Calendar.getInstance();

        // Kita dapat memanipulasi waktu dengan Calendar (calendar.set).
        calendar.set(Calendar.YEAR, 1970);
        calendar.set(Calendar.MONTH, 0);
        calendar.set(Calendar.DATE, 1);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);

        // Kombinasi keduanya
        Date result = calendar.getTime();
        System.out.println(result);


    }
}
