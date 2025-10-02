package operator_pemrograman;
//Untuk menaruh bahasa pemograman atau codingan atau bisa disebut sebuah wadah
import java.util.Scanner;
//Perintah import dalam java untuk menggunakan kelas Scanner
public class operatorAritmatika_1 { //Keyword yang mendefinisikan class yang bisa diakses secara luas
    public static void main(String[] args) { //Salah satu keyword untuk menjalankan suatu program
        Scanner input = new Scanner (System.in); //Untuk mendeteksi system.in yang baru
        System.out.print("Inputkan alas: ");//Perintah untuk menuliskam manual hasil programnya
        int alas = input.nextInt();//Untuk mendeteksi adanya bilangan bulat

        System.out.print("Inputkan tinggi: ");//Perintah untuk menuliskan manual hasil programnya
        int tinggi = input.nextInt();//Untuk mendeteksi adanya bilangan bulat

        double LuasSegitiga = 0.5 *  (alas * tinggi); //Keyword yang mencakup dari bilangan atau angka perpecahan 
        System.out.println("\nMaka Luas Segitiga = " + LuasSegitiga);//Keyword yang diminta untuk memunculkan output sebuah perintah 
        
    }
}
