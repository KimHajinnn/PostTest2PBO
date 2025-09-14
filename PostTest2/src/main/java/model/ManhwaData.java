package model;

public class ManhwaData {
    private String title;
    private String author;
    private int chapter;
    private String genre;
    private String status;
    
    public ManhwaData(String title, String author, int chapter, String genre, String status){
        this.title = title;
        this.author = author;
        this.chapter = chapter;
        this. genre = genre;
        this.status = status;
    }
    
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
}
