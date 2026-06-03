package Praktikum14;
import java.util.Stack;
public class StackDemo16 {
    public static void main(String[] args) {
        Book16 book1 = new Book16("1234", "Dasar Pemrograman");
        Book16 book2 = new Book16("7145", "Hafalah Shalat Delisa");
        Book16 book3 = new Book16("3562", "Muhammad Al-Fatih");

        Stack<Book16> books = new Stack<>();
        books.push(book1);
        books.push(book2);
        books.push(book3);

        Book16 temp = books.peek();

        if (temp != null) {
            System.out.println(temp.toString());
        }
        Book16 temp2 = books.pop();

        if (temp2 !=null) {
            System.out.println(temp2.toString());
        }
        for (Book16 book : books) {
            System.out.println(book.toString());
        }

        System.out.println(books);
    }
}
