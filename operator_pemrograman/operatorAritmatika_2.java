package operator_pemrograman;
//Untuk menaruh bahasa pemograman atau codingan dan bisa disebut juga sebagai wadah
import java.io.*;
//Mengimpor seluruh kelas yang ada di package
public class operatorAritmatika_2 { //Keyword yang mendefinisikan kelas yang bisa diakses secara luas
    public static void main(String[] args) throws IOException {//Salah satu keyword untuk menjalnkan suatu program
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        //Membaca teks karakter dari sebuah sumber input
        System.out.print("Inputkan nilai a: ");//Perintah untuk menuliskan hasilnya dengan manual
        int a = Integer.parseInt(input.readLine());//Untuk mendeteksi adanya bilangan bulat

        System.out.print("Inputkan nilai b: ");//Perintah untuk menuliskan hasilnya dengan manual
        int b = Integer.parseInt(input.readLine());//Untuk mendeteksi adanya bilangan bulat

        System.out.print("Inputkan nilai c: ");//Perintah untuk menuliskan hasilnya dengan manual
        int c = Integer.parseInt(input.readLine());//Untuk mendeteksi adanya bilangan bulat

        int hasil = a + b * c; //Mendeklarasikan hasil bilangan dari variabel a + b * c
        System.out.println("\nMaka Hasil perhitungan = " + hasil);//Untuk memunculkan atau menampilkan hasil output perintah yang diinginkan

    }
    
}
