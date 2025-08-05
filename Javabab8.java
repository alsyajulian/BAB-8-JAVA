/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javabab8;

import javax.swing.JOptionPane;

/**
 *
 * @author PC 24 - LAB R1
 */
public class Javabab8 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
//        
//        for (int a = 0; a < 10; a++) {
//        System.out.println("Halo Dunia");
//        }


//         for (int a = 2; a < 12; a += 2) {
//        System.out.println("Bilanga Genap : " + a);
//        } 


//
//          int baris = 5;
//
//            for (int i = 0; i <= baris; i++) {
//
//            for (int j = 0; j < i; j++) {
//            System.out.print("* ");
//            }
//
//            System.out.println("");
//            }



             int jumlahKelas =
            Integer.parseInt(JOptionPane.showInputDialog(null,
            "Masukan jumlah kelas : ",
            "Input",
            JOptionPane.INFORMATION_MESSAGE));
            String isiKelas[][] = new
            String[jumlahKelas][];
            for (int kelas = 0; kelas < jumlahKelas; kelas++) {String namaKelas = JOptionPane.showInputDialog(null, "NamaKelas :", "Masukan Nama Kelas",
            JOptionPane.INFORMATION_MESSAGE);
            int jumlahKursi = Integer.parseInt(JOptionPane.showInputDialog(null, "Jumlah murid masing - masing kelas : ",
            "Input",
            JOptionPane.INFORMATION_MESSAGE));
            isiKelas[kelas] = new
            String[jumlahKursi];
            System.out.println("Kelas " + namaKelas
            + " : "); for (int kursi = 0; kursi <
            jumlahKursi; kursi++) {
            String namaSiswa = JOptionPane.showInputDialog(null,
            "Nama Siswa", "Kelas " + namaKelas,
            JOptionPane.INFORMATION_MESSAGE); isiKelas[kelas][kursi]
            = namaSiswa;
            System.out.println("Nama Siswa " +
            isiKelas[kelas][kursi]);
            }

 
            System.out.println("----------------------------------------");
            } 
    
                
    } 
}
