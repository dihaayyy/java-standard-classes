package com.example.dihya.classes;

public class RuntimeApp {
    static void main(String[] args) {
        /// Runtime Standard Classes
        // RunTime merupakan informasi environment (dari PC maupun JVM) di tempat aplikasi Java berjalan.
        // Class RunTime pada dasarnya tidak dapat dibuat. Karena secara otomatis, Java akan membuat ...
        // single object. Kita dapat mengaksesnya dengan .getRuntime() dari kelas Runtime.
        Runtime runtime = Runtime.getRuntime();

        // Ada beberapa method dalam Runtime
        // 1. AvailableProcessors() -> mengecek seberapa banyak processor yang device kita punya
        System.out.println(runtime.availableProcessors());

        // 2. freeMemory() -> seberapa banyak memori bebas (free memory) yang JVM punya.
        System.out.println(runtime.freeMemory());

        // 3. maxMemory() -> seberapa banyak memori maksimum yang JVM punya
        System.out.println(runtime.maxMemory());

        // 4. totalMemory() -> keseluruhan memori yang JVM punya
        System.out.println(runtime.totalMemory());

        // 5. gc() -> untuk menjalankan Garbage Collector.
        // gc sebelumnya sudah diakses juga di sistem. tapi sebenernya gc tuh berasal dari Runtime.
    }
}
