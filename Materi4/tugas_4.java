package Materi4;
import javax.swing.JOptionPane;

public class tugas_4 {
    public static void main(String[] args) {
        String nama = JOptionPane.showInputDialog("Inputkan nama lengkap");
        String nis = JOptionPane.showInputDialog("Inputkan NIS");
        int umur = Integer.parseInt(JOptionPane.showInputDialog("Inputkan umur"));
        String alamat = JOptionPane.showInputDialog("Inputkan alamat rumah");

        // menampilkan output
        System.out.println("\n======= Output=======");
        System.out.println("Nama Lengkap: " + nama);
        System.out.println("NIS: " + nis);
        System.out.println("Umur: " + umur + " tahun");
        System.out.println("Alamat rumah " + alamat);
        
        
    }
}
