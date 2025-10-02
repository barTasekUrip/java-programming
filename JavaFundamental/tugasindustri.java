package JavaFundamental;

import javax.swing.JOptionPane;

public class tugasindustri {
    public static void main(String[] args) {
        String inputnilai = JOptionPane.showInputDialog("Masukkan nilai raport");
        int nilai = Integer.parseInt(inputnilai);

        String inputumur = JOptionPane.showInputDialog("Masukkan umur");
        int umur = Integer.parseInt(inputumur);

        boolean lulus = (nilai >= 78) && (umur >= 15);

        JOptionPane.showMessageDialog
    }
    
}
