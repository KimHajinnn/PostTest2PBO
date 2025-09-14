    NAMA     : Christian Amsal Asimaro Lumban Tobing
    NIM      : 2409116053
# PostTest2PBO

# A. DESKRIPSI SINGKAT
Hasil Pengerjaan PostTest dengan Tema _**"Manajemen Daftar Komik/Manhwa Online"**_ merupakan sebuah Aplikasi Manajemen Komik/Manhwa berbasis Teks dengan membuat 3 Package untuk menjalankan programnya yaitu :
1. Package Model {_'ManhwaData.java'_} (Sebagai tempat atribut dan constructor)
2. Package Service {_'InteractManhwa.java'_} (CRUD: tambah, tampil, update, hapus & tambahan fitur Search)
menerapkan konsep CRUD (Create, Read, Update, Delete) yang dimana memungkinkan pengguna untuk :
- Menambah Data Manhwa
- Melihat Daftar Manhwa
- Mengubah Data Manhwa
- Menghapus Data Manhwa.
3. Package Main {_'Main.java'_} (Sebagai Menu Utama Program)

# B. PENJELASAN ALUR PROGRAM
## 1. Menu Utama
Menampilkan Menu utama yang terdapat
1. Add Manhwa to Manhwa List = Untuk Menambahkan data Manhwa baru ke daftar
2. Show Manhwa List = Untuk Menampilkan Data Manhwa 
3. Update Manhwa from Manhwa List = Untuk Mengubah Data Manhwa
4. Delete Manhwa from Manhwa List = Untuk Menghapus Data Manhwa
5. Search Manhwa from Manhwa List = Fitur Untuk Mencari Data Manhwa
6. Leaving Manhwa Online = Untuk Keluar/Berhenti dari Program

## 2. Add Manhwa to Manhwa List
- Menanmbahkan data Manhwa baru ke daftar dengan mengisi data Seperti judul, author, chapter, genre, dan status Manhwa.
- Data akan dimasukkan ke dalam List Data Manhwa.
- Program Menampilkan _"<3 Manhwa Berhasil Ditambahkan <3"_ Setelah Menginput data Manhwa.

## 3. Show Manhwa List
- Jika Data Manhwa Masih kosong maka akan menampilkan pesan _"List Manhwa Kosong"_.
- Jika ada terdapat Data maka akan menampilkan seluruh manhwa dengan nomor urut, judul, author, chapter, genre, dan status Manhwa.

## 4. Update Manhwa from Manhwa List
- Program akan menampilkan daftar manhwa terlebih dahulu.
- Memilih nomor manhwa yang akan diperbarui.
- Jika Nomor yang dipilih valid, maka akan muncul submenu :
  - Update Title
  - Update Author
  - Update Chapter
  - Update Genre
  - Update Status
- Jika Nomor yang dipilih tidak valid, maka akan muncul pesan _"!X Nomor Tidak Valid X!"_.
- Jika menginput selain angka, maka akan muncul pesan _"!!! Erorr, Input harus berupa angka. Silahkan coba lagi!!!"_. 
- memilih opsi dan input data baru, data akan langsung diperbarui.

## 5. Delete Manhwa from Manhwa List
- Program menampilkan daftar manhwa terlebih dahulu.
- Memilih nomor manhwa yang akan dihapus.
- Jika nomor valid, maka data dihapus dari List Data Manhwa.
- Jika nomor tidak valid, maka akan muncul pesan _"!X Nomor Tidak Valid X!"_.

## 6. Search Manhwa from Manhwa List
- Memasukkan judul apa yang ingin di cari.
- jika judul yang dimasukkan ada, maka program akan menampilkan semua judul yang berkaitan.
- jika judul yang dimasukkan tidak ada, maka akan muncul pesan _"Manhwa dengan Judul *judul yang di input* tidak ditemukan"_

## 6. Leaving Manhwa Online
- Menampilkan pesan :
  
      Keluar dari Program.<3 TERIMA KASIH <3
- Program Berhenti.


# C. PENJELASAN CODE
## 1. Package Model
### 1.1 Package
```java
package model;
```
- Menyimpan Class di dalam package 'Model'.

### 1.2 Class ManhwaData
```java
public class ManhwaData {
```
- Membuat Class ManhwaData
- Class Bersifat Publik, yang dimana agar nanti class dapat access di package lain.

### 1.3 Atribut
```java
private String title;
private String author;
private int chapter;
private String genre;
private String status;
```
- Membuat 5 atribut yang mewakili data manhwa
  - judul manhwa (_Title_)
  - nama author (_Author_)
  - jumlah chapter (_Chapter_)
  - Genre Fantasy/Romance/Adventure (_Genre_)
  - Status Manhwa Ongoing/Finished/Hiatus (_Status_)
- Menerapkan _Private_, agar hanya dapat diakses di dalam class ManhwaData.

### 1.4 Constructor
```java
public ManhwaData(String title, String author, int chapter, String genre, String status){
    this.title = title;
    this.author = author;
    this.chapter = chapter;
    this.genre = genre;
    this.status = status;
}
```
- Constructor dipanggil saat objek baru dibuat dengan _new ManhwaData (Value dari atribut)_.
- _this_ di pakai untuk membedakan antara parameter method dengan atribut class.

### 1.5 Getter & Setter
```java
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    
    public int getChapter() {
        return chapter;
    }
    public void setChapter(int chapter) {
        this.chapter = chapter;
    }
    
    public String getGenre() {
        return genre;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }
    
    public String getStatus() {
        return status;
    }
    public void setStatus(String status){
        this.status = status;
    }

```
- Getter dipakai untuk mengambil nilai atribut, sedangkan setter dipakai untuk mengubah nilai atribut.
- contohnya seperti _get*_Atribut_*()_ untuk mengembalikan atribut, sedangkan _set*_Atribut_*("New *_Atribut_*")_ untuk mengubah atribut.

## 2. Package Service
### 2.1 Struktur Umum
```java
package Service;

import java.util.ArrayList;
import java.util.Scanner;
import model.ManhwaData;

```
- Menyimpan class di package service.
- Mengimport _ArrayList_ untuk menyimpan daftar manhwa, _Scanner_ untuk membaca input, _model.ManhwaData_ untuk memanggil model class yang menyimpan data manhwa.

### 2.2 Class & Variabel
```java
public class InteractManhwa {
    private final ArrayList<ManhwaData> daftarManhwa = new ArrayList<>();
    private final Scanner input = new Scanner(System.in);
```
- Membuat Class _InteractManhwa_ untuk menyimpan fitur CRUD
- membuat arrayList dengan nama daftarManhwa untuk menjadi list yang menyimpan semua data manhwa.
- membuat input dengan Scanner.

### 2.3 Constructor
```java
public InteractManhwa(){
    daftarManhwa.add(new ManhwaData("Solo Leveling", "Chugong", 179, "Action/Adventure/Fantasy", "Completed"));
    daftarManhwa.add(new ManhwaData("Omniscient Reader’s Viewpoint", "Redice Studio", 278, "Action/Adventure/Fantasy", "Ongoing"));
    daftarManhwa.add(new ManhwaData("The Novel’s Extra (Remake)", "Jee Gab Song", 142, "Action", "Ongoing"));
    daftarManhwa.add(new ManhwaData("Revenge of the Iron-Blooded Sword Hound", "I Stepped On Lego", 129, "Action/Fantasy/Martial Arts", "Ongoing"));
}
```
- Mengisi Constructor, sehingga saat program dijalankan otomatis sudah ada 4 Manhwa didalam List Manhwa.

### 2.4 Method _getValidAngka_
```java
private int getValidAngka(String message){
    while (true) {            
        System.out.print(message);
        if (input.hasNextInt()){
            int value = input.nextInt();
            input.nextLine();
            return value;
        } else{
            System.out.println("!!! Erorr, Input harus berupa angka. Silahkan coba lagi!!!");
            input.nextLine();
        }
    }
}
```
- Method _getValidAngka_ memastikan input yang diterima adalah angka atau int.
- Jika user memasukkan selain angka, maka program menampilkan error & meminta input ulang.

### 2.5 Method addManhwa
```java
public void addManhwa(){
    ...
    daftarManhwa.add(new ManhwaData(title, author, chapter, genre, status));
    System.out.println("<3 Manhwa Berhasil Ditambahkan <3");
}
```
- Meminta user memasukkan data baru seperti judul, author, chapter, genre, status, kemudian data akan disimpan didalam list _daftarManhwa_.

### 2.6 Method showManhwa
```java
public void showManhwa() {
    System.out.println("===== List Manhwa =====");
    if (daftarManhwa.isEmpty()) {
        System.out.println("List Manhwa Kosong");
    } else{
        for (int i = 0; i < daftarManhwa.size(); i++) {
            ManhwaData Number = daftarManhwa.get(i);
            ...
        }
    }
}
```
- Menampilkan seluruh manhwa yang ada di dalam List _daftarManhwa_.
- Jika List kosong, maka program akan menampilkan pesan "_List Manhwa Kosong_".

### 2.7 Method updateManhwa
```java
public void updateManhwa(){
    showManhwa();
    if (daftarManhwa.isEmpty()) return;

    int index = getValidAngka("Pilih No. Manhwa untuk di update : ");
    
    if (index > 0 && index <= daftarManhwa.size()) {
        ManhwaData Number = daftarManhwa.get(index - 1);
        ...
        int pilihan = getValidAngka("Pilih bagian mana yang ingin di update : ");
        
        switch (pilihan) {
            case 1 -> Number.setTitle(input.nextLine());
            case 2 -> Number.setAuthor(input.nextLine());
            case 3 -> Number.setChapter(getValidAngka("Input Chapter terbaru : "));
            case 4 -> Number.setGenre(input.nextLine());
            case 5 -> Number.setStatus(input.nextLine());
            default -> System.out.print("!!! Pilihan tidak Valid !!!");
        }
        System.out.println("<3 Update Berhasil <3");
    } else{
        System.out.println("!X Nomor Tidak Valid X!");
    }
}
```
- Pertama - tama, program akan Menampilkan daftar manhwa yang ada di List _daftarManhwa_.
- Program akan Meminta user untuk memilih nomor manhwa yang ingin diupdate.
- User bisa update salah satu atribut, mau itu Judul, Author, Chapter, Genre, ataupun Status.

### 2.8 Method deleteManhwa
```java
public void deleteManhwa() {
    if (daftarManhwa.isEmpty()) return;

    int index = getValidAngka("Pilih No. Manhwa yang ingin dihapus : ");
    
    if (index > 0 && index <= daftarManhwa.size()) {
        daftarManhwa.remove(index - 1);
        System.out.println("<3 Manhwa Berhasil dihapus <3");
    } else{
        System.out.println("!X Nomor Tidak Valid X!");
    }
}
```
- Menghapus manhwa berdasarkan nomor urut yang dipilih.
- validasi akan mengecek, jika nomor tidak valid, maka program menampilkan error.

### 2.9 Method searchManhwa
```java
public void searchManhwa() {
    System.out.print("Masukkan Judul Manhwa yang ingin dicari : ");
    String keyWord = input.nextLine().toLowerCase();

    boolean found = false;
    for (ManhwaData Number : daftarManhwa) {
        if (Number.getTitle().toLowerCase().contains(keyWord)) {
            ...
            found = true;
        }
    }

    if (!found) {
        System.out.println("Manhwa dengan Judul " + keyWord + " tidak ditemukan");
    }
}
```
- User diminta untuk memasukkan keyword judul yang ingin dicari.
- Program mencari semua manhwa yang judulnya mengandung keyword tersebut dan menampilkannya.
- jika tidak ada yang cocok, maka program akan menampilkan pesan "tidak ditemukan".
  
## 3. Package Main
### 3.1 Struktur Umum
```java
package Main;

import Service.InteractManhwa;
import java.util.Scanner;
```
- Class Main akan disimpan di dalam package Main.
- memanggil class dalam package yang berisi CRUD manhwa.
- Mengimpor _Scanner_ untuk membaca input

### 3.2 Method main
```java
public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    InteractManhwa layananManhwa = new InteractManhwa();
    int menu = 0;
```
- memanggil main yang dimana menjadi titik masuk program Java.
- menggunakan _'InteractManhwa layananManhwa = new InteractManhwa();'_ untuk membuat objek layanan yang menangani semua operasi CRUD manhwa.

### 3.3 Menu
```java
do {            
    System.out.println("===== Manhwa Online =====");
    System.out.println("1. Add Manhwa to Manhwa List");
    System.out.println("2. Show Manhwa List");
    System.out.println("3. Update Manhwa from Manhwa List");
    System.out.println("4. Delete Manhwa from Manhwa List");
    System.out.println("5. Search Manhwa from Manhwa List");
    System.out.println("6. Leaving Manhwa Online");
    System.out.print("Pilih Menu : ");
```
- Program menampilkan menu pilihan CRUD (Tambah manhwa, menampilkan daftar manhwa, Update data manhwa, Hapus manhwa, Cari manhwa dan keluar dari program).

### 3.4 Validasi Input Menu
```java
if (!input.hasNextInt()) {
    System.out.println("Input harus berupa angka");
    input.nextLine();
    continue;
}
```
- untuk Mengecek apakah input berupa angka atau tidak.
- Jika tidak, maka akan menampilkan pesan error dan ulang menu.

### 3.5 Switch-Case Menu
```java
menu = input.nextInt();
input.nextLine();

switch (menu) {
    case 1 -> layananManhwa.addManhwa();
    case 2 -> layananManhwa.showManhwa();
    case 3 -> layananManhwa.updateManhwa();
    case 4 -> layananManhwa.deleteManhwa();
    case 5 -> layananManhwa.searchManhwa();
    case 6 -> System.out.println("Keluar dari Program.<3 TERIMA KASIH <3");
    default -> System.out.println("!X Menu tidak Valid X!");
}
```
- untuk Membaca input menu.
- Sesuai dengan angka yang dipilih, program memanggil method CRUD dari _InteractManhwa_:
  - 1 = tambah manhwa
  - 2 = tampilkan daftar
  - 3 = update
  - 4 = delete
  - 5 = search
  - 6 = keluar program
- Jika input tidak sesuai (_default_) → tampilkan pesan error. 

### 3.6 Perulangan Program
```java
} while (menu != 6);
```
- Program akan terus berulang menampilkan menu sampai user memilih berhenti di menu 6 (keluar).
