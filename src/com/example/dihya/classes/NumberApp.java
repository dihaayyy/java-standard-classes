package com.example.dihya.classes;

public class NumberApp {
    static void main(String[] args) {
        /// Number Standard Classes
        // Selain String, Number juga merupakan salah satu bagian dari Java Standard Classes.

        // Ketentuannya adalah sebagai berikut: untuk method methodnya:
        // byte byteValue() -> untuk mengubah ke tipe data byte
        // double doubleValue() -> untuk mengubah ke tipe data double
        // int intValue() -> untuk mengubah ke tipe data int
        // long longValue() -> untuk mengubah ke tipe data long
        // short shortValue() -> untuk mengubah ke tipe data short

        // Contoh
        Integer intValue = 88;
        Byte byteValue = intValue.byteValue();
        Double doubleValue = byteValue.doubleValue();
        Long longValue = doubleValue.longValue();
        Short shortValue = longValue.shortValue();

        // Selain itu, kita juga bisa mengkonversi String ke number.
        // Tipe data yang di support adalah Long, Short, Integer, dan Byte.
        // Ada 2 cara - untuk primitive dan non primitive
        // 1. Primitive menggunakan parseXYZ(tipedata) -> contoh ParseInt();
        int angkaPrimitif = Integer.parseInt("90");
        System.out.println(angkaPrimitif);
        System.out.println(int.class.isPrimitive()); // output: True

        // 2. Non-Primitive bisa menggunakan valueOf();
        Integer angkaNonPrimitif = Integer.valueOf("99");
        System.out.println(angkaNonPrimitif);
        System.out.println(Integer.class.isPrimitive()); // output: False

    }
}
