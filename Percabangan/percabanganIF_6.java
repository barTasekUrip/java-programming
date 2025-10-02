package Percabangan;

import javax.swing.JOptionPane;

public class percabanganIF_6 {
    public static void main(String[] args) {
        // Menampilkan dialog untuk memasukkan kode plat nomor kendaraan
        String platnomor = JOptionPane.showInputDialog("Inputkan kode plat nomor kendaraan");

        // Menggunakan switch-case untuk menentukan lokasi berdasarkan kode plat nomor
        switch (platnomor) {
            case "P":  // Jika plat nomor dimulai dengan 'P'
                System.out.println("Jember, Banyuwangi, Bondowoso, Situbondo");
                break;  // Keluar dari switch setelah case P dieksekusi
            case "N":  // Jika plat nomor dimulai dengan 'N'
                System.out.println("Lumajang, Probolinggo, Pasuruan, Malang");
                break;  // Keluar dari switch setelah case N dieksekusi
            case "L":  // Jika plat nomor dimulai dengan 'L'
                System.out.println("Surabaya");
                break;  // Keluar dari switch setelah case L dieksekusi
            default:  // Jika plat nomor yang dimasukkan tidak sesuai dengan case di atas
                System.out.println("Yang Anda inputkan tidak tersedia dalam data kami");
        }
    }
}
