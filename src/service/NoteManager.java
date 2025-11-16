package service;

import java.util.ArrayList;
import model.Note;

//Kelas NoteManager digunakan sebagai pengelola data catatan.
// Berisi fungsi untuk menambah, mengubah, dan menghapus catatan.
public class NoteManager {

    // List untuk menyimpan semua catatan
    private ArrayList<Note> notes = new ArrayList<>();

    //Menambah catatan baru ke dalam list
    public void tambah(Note note) {
        notes.add(note);
    }

    //Mengubah catatan berdasarkan index
    public void ubah(int index, Note noteBaru) {
        notes.set(index, noteBaru);
    }

    //Menghapus catatan berdasarkan index
    public void hapus(int index) {
        notes.remove(index);
    }

    //Mendapatkan semua catatan dalam bentuk ArrayList
    public ArrayList<Note> getSemua() {
        return notes;
    }
}
