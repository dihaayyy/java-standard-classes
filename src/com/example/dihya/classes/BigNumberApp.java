package com.example.dihya.classes;

import java.math.BigDecimal;
import java.math.BigInteger;

public class BigNumberApp {
    static void main(String[] args) {
        /// Big Number Standard Classes
        // As we know, Integer, Long, Double, itu ada batasnya.
        // Namun, bagaimana kalau data kita melebihi jumlah batas dari tipe data tersebut?
        // Solusinya adalah dengan menggunakan BigNumber.

        // Ada 2 BigNumber Standard Classes:
        // 1. BigInteger -> untuk menampung data Integer yang sudah melampaui batas default Integer,
        // 2. BigDecimal -> untuk menampung data Decimal (float) yang sudah melampaui batas defaultnya.
        // Keduanya parameternya bersifat String

        // Contoh BigInteger
        BigInteger a = new BigInteger("10000000000000");
        BigInteger b = new BigInteger("10000000000000");

        // Operasi bigInteger maupun bigDecimal adalah sebagai berikut
        /*
        1. .add() setara '+',
        2. .substract() setara '-',
        3. .multiply() setara '*',
        4. .divide() setara '/',
        5. .mod setara '%'

        dan masih banyak lagi ...
        * */

        var c = a.add(b);
        System.out.println(c);

        // BigDecimal
        BigDecimal d = new BigDecimal("2999.999");
        BigDecimal e = new BigDecimal("1999.999");

        var f = d.add(e);
        System.out.println(f);
    }
}
