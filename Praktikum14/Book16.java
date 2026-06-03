package Praktikum14;

public class Book16 {
    public String isbn;
    public String title;

    public Book16(){

    }

    public Book16(String isbn, String title){
        this.isbn = isbn;
        this.title = title;
    }

    public String toString(){
        return "ISBN: " + this.isbn + "Title: " + this.title;
    }
}
