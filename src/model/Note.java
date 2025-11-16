package model;

 //Kelas Note berfungsi sebagai model data
 //untuk menyimpan judul dan isi dari sebuah catatan.
 
public class Note {
    // Variabel untuk menyimpan judul catatan
    private String judul;
    
     // Variabel untuk menyimpan isi catatan
    private String isi;

    //Constructor untuk membuat objek Note baru
    public Note(String judul, String isi) {
        this.judul = judul;
        this.isi = isi;
    }

    //Mendapatkan judul catatan
    public String getJudul() {
        return judul;
    }

    //Mendapatkan isi catatan
    public String getIsi() {
        return isi;
    }

    //Mengubah judul catatan
    public void setJudul(String judul) {
        this.judul = judul;
    }

    //Mengubah isi catatan
    public void setIsi(String isi) {
        this.isi = isi;
    }

    //Menentukan teks yang ditampilkan di JList
    @Override
    public String toString() {
        return judul; 
    }
}
