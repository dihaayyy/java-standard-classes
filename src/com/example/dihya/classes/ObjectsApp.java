package com.example.dihya.classes;

import java.util.Objects;

public class ObjectsApp {

    public static class Data {
        private String data;

        // Getter & Setter
        public String getData() {
            return data;
        }

        public void setData(String data) {
            this.data = data;
        }

        // Constructor
        public Data(String data) {
            this.data = data;
        }

        // Equals & Hashcode
        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;

            Data data1 = (Data) o;
            return Objects.equals(data, data1.data);
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(data);
        }

        // ToString()
        @Override
        public String toString() {
            return "Data{" +
                    "data='" + data + '\'' +
                    '}';
        }
    }

    static void main(String[] args) {
        /// Objects Standarc Classes
        // Note: Objects tidak sama dengan object yang sebelumnya!

        // Object merupakan class utility berbasis static method, yang bisa digunakan ...
        // untuk operasi object, atau mengecek ketentuan sebelum codenya dijalankan.

        execute(null);

    }

    public static void execute(String data) {

        // Cara biasa
//        System.out.println(data.toString());
//        System.out.println(data.hashCode());
        // Akan menimbulkan error NullPointerException
        // Karena data nya null.

        // Kita bisa memakai Objects juga kalau seperti ini
        System.out.println(Objects.toString(data));
        System.out.println(Objects.hashCode(data));

        // Akan menampilkan outputnya walaupun null. Dan untuk hashcode, itu akan default sebagai 0, ...
        // Kalau data nya itu null.

    }
}
