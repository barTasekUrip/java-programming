package OperatorAssigment;

import javax.swing.JOptionPane;

public class operatorAssigmentLat2 {
    public static void main(String[] args) {
        int sirup = 73;
        int deterjen = 15;
        int mie = 10;
        int minuman = 54;
        int snack = 100;

        sirup += Integer.parseInt(JOptionPane.showInputDialog("Berapa banyak jumlah sirup yang datang?"));
        deterjen += Integer.parseInt(JOptionPane.showInputDialog("Berapa jumlah deterjen yang datang?"));
        mie += Integer.parseInt(JOptionPane.showInputDialog("Berapa jumlah mie yang datang?"));
        minuman += Integer.parseInt(JOptionPane.showInputDialog("Berapa banyak jumlah minuman yang datang?"));
        snack += Integer.parseInt(JOptionPane.showInputDialog("Berapa banyak jumlah snack yang datang hari ini?"));

        System.out.println("Berikut ini daftar stok barang yang ada di toko ");
        System.out.println("Sirup: " + sirup + " botol");
        System.out.println("Deterjen: " + deterjen + " bungkus");
        System.out.println("Mie: " + mie + " bungkus");
        System.out.println("Minuman: " + minuman + " botol");
        System.out.println("Snack: " + snack + "bungkus");
        
    }
    
}
