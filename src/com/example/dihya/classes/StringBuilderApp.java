package com.example.dihya.classes;

public class StringBuilderApp {
    static void main(String[] args) {
        /// StringBuilder dan StringBuffer

        // Di awal awal. kita diajarkan untuk assign string seperti pada umumnya
        long startManual = System.nanoTime();
        String name = "Dihya";
        System.out.println(name);

        // Begitupun juga ketika kita ingin menambahkan atau mengoverride string
        name = name + " " + "Qalby";
        System.out.println(name); // output: Dihya Qalby

        name = name + " " + "Dihya Qalby";
        System.out.println(name); // output: Dihya Qalby Dihya Qalby
        long endManual = System.nanoTime();

        // Nah tapi, untuk pembuatan String seperti diatas, itu sangat "boros memori".
        // Karena Java, jika ditambahkan sebuah string baru, dia tidak mengoverride stringnya,
        // Namun, Java akan menambahkan String baru.
        // Jadi walaupun kelihatannya tetap 1, dan tersimpan di 1 variabel, namun di balik layar,
        // Java harus bekerja membuat String baru.

        // Jadi, apa solusinya?
        // Solusinya adalah menerapkan StringBuilder, atau StringBuffer.

        // Apa perbedaan antara keduanya?
        // StringBuilder itu tidak thread safe. Jadi kalau kita butuh manipulasi string yang ...
        // tidak berjalan secara paralel, StringBuffer bisa jadi solusi.

        long startBuilder = System.nanoTime();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Dihya");
        stringBuilder.append(" ");
        stringBuilder.append("Qalby");
        stringBuilder.append(" ");
        stringBuilder.append("Dihya Qalby");

        String nameBuilder = stringBuilder.toString();
        System.out.println(nameBuilder);
        long endBuilder = System.nanoTime();

        // Sementara StringBuffer, itu thread safe. Ini dibutuhkan jika kita perlu manipulasi string ...
        // yang berjalan secara paralel.
        long startBuffer = System.nanoTime();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Dihya");
        stringBuffer.append(" ");
        stringBuffer.append("Qalby");
        stringBuffer.append(" ");
        stringBuffer.append("Dihya Qalby");

        String nameBuffer = stringBuffer.toString();
        System.out.println(nameBuffer);
        long endBuffer = System.nanoTime();

        // Kita akan bandingkan ketiganya:
        System.out.println("Hasil Manual  : " + name + " | Waktu: " + (endManual - startManual) + " ns");
        System.out.println("Hasil Builder : " + nameBuilder + " | Waktu: " + (endBuilder - startBuilder) + " ns");
        System.out.println("Hasil Buffer  : " + nameBuffer + " | Waktu: " + (endBuffer - startBuffer) + " ns");

        /*
        Output:
            Dihya
            Dihya Qalby
            Dihya Qalby Dihya Qalby
            Dihya Qalby Dihya Qalby
            Dihya Qalby Dihya Qalby
            Hasil Manual  : Dihya Qalby Dihya Qalby | Waktu: 15637000 ns
            Hasil Builder : Dihya Qalby Dihya Qalby | Waktu: 66800 ns
            Hasil Buffer  : Dihya Qalby Dihya Qalby | Waktu: 267600 ns

            StringBuilder lebih cepat karena tanpa proses synchronization.

            StringBuffer lebih lambat ~4x dari StringBuilder karena harus menyiapkan kunci Thread Safe.

            String Manual, paling lambat. Karena gabungan dari pembuatan objek baru di memori, dan ...
            waktu pemanasan awal JVM.
         */

    }
}
