package Service;

import java.util.ArrayList;
import java.util.Scanner;
import model.ManhwaData;

public class InteractManhwa {
    private final ArrayList<ManhwaData> daftarManhwa = new ArrayList<>();
    private final Scanner input = new Scanner(System.in);
    
    public InteractManhwa(){
        daftarManhwa.add(new ManhwaData("Solo Leveling", "Chugong", 179, "Action/Adventure/Fantasy", "Completed"));
        daftarManhwa.add(new ManhwaData("Omniscient Reader’s Viewpoint", "Redice Studio", 278, "Action/Adventure/Fantasy", "Ongoing"));
        daftarManhwa.add(new ManhwaData("The Novel’s Extra (Remake)", "Jee Gab Song", 142, "Action", "Ongoing"));
        daftarManhwa.add(new ManhwaData("Revenge of the Iron-Blooded Sword Hound", "I Stepped On Lego", 129, "Action/Fantasy/Martial Arts", "Ongoing"));
    }
    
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
    
    public void addManhwa(){
        System.out.print("Input Judul Manhwa : ");
        String title = input.nextLine();
        System.out.print("Input Author Manhwa : ");
        String author = input.nextLine();
        int chapter = getValidAngka("Input Manhwa Chapter : ");
        System.out.print("Input Genre Manhwa : ");
        String genre = input.nextLine();
        System.out.print("Input Status Manhwa : ");
        String status = input.nextLine();
        
        daftarManhwa.add(new ManhwaData(title, author, chapter, genre, status));
        System.out.println("<3 Manhwa Berhasil Ditambahkan <3");
    }
    
    public void showManhwa() {
        System.out.println("===== List Manhwa =====");
        if (daftarManhwa.isEmpty()) {
            System.out.println("List Manhwa Kosong");
        } else{
            for (int i = 0; i < daftarManhwa.size(); i++) {
                ManhwaData Number = daftarManhwa.get(i);
                System.out.println("====================================");
                System.out.println("No Manhwa       : " + (i + 1));
                System.out.println("Judul           : " + Number.getTitle());
                System.out.println("Author          : " + Number.getAuthor());
                System.out.println("Chapter         : " + Number.getChapter());
                System.out.println("Genre           : " + Number.getGenre());
                System.out.println("Status Manhwa   : " + Number.getStatus());
                System.out.println("====================================");
            }
        }
    }
    
    public void updateManhwa(){
        showManhwa();
        if (daftarManhwa.isEmpty()) return;
        
        int index = getValidAngka("Pilih No. Manhwa untuk di update : ");
        
        if (index > 0 && index <= daftarManhwa.size()) {
            ManhwaData Number = daftarManhwa.get(index - 1);
            System.out.println("===== Update Manhwa =====");
            System.out.println("1. Judul Manhwa");
            System.out.println("2. Author Manhwa");
            System.out.println("3. Chapter Manhwa");
            System.out.println("4. Genre Manhwa");
            System.out.println("5. Status Manhwa");
            int pilihan = getValidAngka("Pilih bagian mana yang ingin di update : ");
            
            switch (pilihan) {
                case 1 -> {
                    System.out.print("Input Judul terbaru : ");
                    Number.setTitle(input.nextLine());
                }
                case 2 -> {
                    System.out.print("Input Author terbaru : ");
                    Number.setAuthor(input.nextLine());
                }
                case 3 -> {
                    Number.setChapter(getValidAngka("Input Chapter terbaru : "));
                }
                case 4 -> {
                    System.out.print("Input Genre terbaru : ");
                    Number.setGenre(input.nextLine());
                }
                case 5 -> {
                    System.out.print("Input Status terbaru : ");
                    Number.setStatus(input.nextLine());
                }
                default -> {
                    System.out.print("!!! Pilihan tidak Valid !!!");
                }
            }
            System.out.println("<3 Update Berhasil <3");
        } else{
            System.out.println("!X Nomor Tidak Valid X!");
        }
    }
    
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
    
    public void searchManhwa() {
        System.out.print("Masukkan Judul Manhwa yang ingin dicari : ");
        String keyWord = input.nextLine().toLowerCase();
        
        boolean found = false;
        for (ManhwaData Number : daftarManhwa) {
            if (Number.getTitle().toLowerCase().contains(keyWord)) {
                System.out.println("==================================");
                System.out.println("Judul Manhwa    : " + Number.getTitle());
                System.out.println("Author          : " + Number.getAuthor());
                System.out.println("Chapter         : " + Number.getChapter());
                System.out.println("Genre           : " + Number.getGenre());
                System.out.println("Status Manhwa   : " + Number.getStatus());
                System.out.println("==================================");
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("Manhwa dengan Judul " + keyWord + " tidak ditemukan");
        }
    }
}
