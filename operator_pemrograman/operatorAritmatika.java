package operator_pemrograman; 
//Untuk menaruh bahasa pemograman dan codingan atau bisa disebut sebagai wadah
public class operatorAritmatika { //Keyword yang mendefinisikan class yang bisa diakses secara luas
    public static void main(String[] args) { //Salah satu keyword untuk menjalankan suatu program
    int angka1 = 10; //Mendeklarasikan sebuah variabel yaitu angka1
    int angka2 = 5; //Mendeklarasikan sebuah variabel yaitu angka2
    int hasil; //Mendeklarasikan sebuah hasil penjumlahan dari variabel angka1 dan angka2

    //Penjumalahan 
    hasil = angka1 + angka2;
    System.out.println("Hasil penjumalahan = " + hasil); //Untuk memunculkan hasil output penjumlahan dari variabel angka1 dan angka2

    //Pengurangan 
    hasil = angka1 - angka2;
    System.out.println("Hasil pengurangan = " + hasil); //Untuk memunculkan hasil output pengurangan dari variabel angka1 dan angka2

    //Perkalian 
    hasil = angka1 * angka2;
    System.out.println("Hasil perkalian = " + hasil); //Untuk memunculkan hasil output perkalian dari variabel angka1 dan angka2

    //Modulus 
    hasil = angka1 % angka2;
    System.out.println("Hasil modulus = " + hasil); //Untuk memunculkan hasil output modulus dari variabel angka1 dan angka2

    }
}
