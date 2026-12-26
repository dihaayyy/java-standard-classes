package com.example.dihya.classes;

import java.util.Arrays;

public class ArraysApp {
    static void main(String[] args) {
        /// Arrays Standard Classes
        // Arrays class adalah class yang berisi static method, yg bisa digunakan utk ...
        // memanipulasi data array, seperti pencarian dan pengurutan.

        // Ada beberapa method di Arrays class:
        /*
        1. binarySearch(array,value) -> mencari value di array,
        2. copyOf(...) -> menyalin data array,
        3. equals(array1, array2) -> membandingkan array1 dan array2,
        4. sort(array) -> mengurutkan array,
        5. toString(array) -> mengubah array menjadi String.
        ... dan masih banyak lagi ...
        * */

        int[] numbers = {
                1, 2, 3456, 2, 1, 3, 5, 999, 666, 9, 6, 2, 6, 8, 8, 1, 3, 10
        };

        // Kita bisa mengurutkan Arrays dengan .sort().
        Arrays.sort(numbers);

        System.out.println(Arrays.toString(numbers));

        // Selain itu kita juga bisa melakukan binarySearch di dalam Arraynya
        System.out.println(Arrays.binarySearch(numbers, 5));
        System.out.println(Arrays.binarySearch(numbers, 3456));
        System.out.println(Arrays.binarySearch(numbers, 11));

        // Kita juga dapat menduplikat Array dengan .copyOf()
        int[] numbersDuplicated = Arrays.copyOf(numbers, 5); // mengambil 5 angka pertama dari numbers
        System.out.println(Arrays.toString(numbersDuplicated));

        // Kita juga dapat menduplikat Array dari range sekian ke range sekian dengan .copyOfRange()
        int[] numbersDuplicatedInRange = Arrays.copyOfRange(numbers, 6, 10);
        System.out.println(Arrays.toString(numbersDuplicatedInRange));
    }
}
