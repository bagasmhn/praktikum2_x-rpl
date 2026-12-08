/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pratikum2;

/**
 *
 * @author bagas
 */
public class Pratikum2 {

    public static void main(String[] args) {
        System.out.println("mencoba operator");
        System.out.println("1. modulus"); 
        int abdur;
        abdur = 90;
        abdur %= 50;
        System.out.println("hasil dari modulus : "+ abdur) ;
        abdur *=4;
        System.out.println("hasil dari perkalian : "+abdur) ;
        boolean hasil_banding;
        hasil_banding = abdur ==10;
        System.out.println("apakah abdur = 10? : "
                +hasil_banding);
        hasil_banding = abdur >=160;
        System.out.println("apakah abdur >= 160 ?"
                +hasil_banding);
    }
}
