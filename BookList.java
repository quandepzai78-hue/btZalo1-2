/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btZalo2OOPBOOK;
import java.util.ArrayList;
import java.util.List;

public class BookList {
    private ArrayList<Book> bookList;

    public BookList() {
        this.bookList = new ArrayList<>();
    }

    public BookList(ArrayList<Book> bookList) {
        this.bookList = bookList;
    }

    public ArrayList<Book> getBookList() {
        return bookList;
    }

    public void setBookList(ArrayList<Book> bookList) {
        this.bookList = bookList;
    }

    // 1. Add new textbook
    public void addTextBook(TextBook tb) {
        bookList.add(tb);
    }

    // 2. Add new reference book
    public void addReferenceBook(ReferenceBook rb) {
        bookList.add(rb);
    }

    // 3. Update book by id: returns true if updated
    public boolean updateBookById(String id, Book newInfo) {
        Book b = findBookById(id);
        if (b == null) return false;
        // update common fields
        b.setTitle(newInfo.getTitle());
        b.setBasePrice(newInfo.getBasePrice());
        // if types match, update subtype-specific fields
        if (b instanceof TextBook && newInfo instanceof TextBook) {
            ((TextBook) b).setSubject(((TextBook) newInfo).getSubject());
        } else if (b instanceof ReferenceBook && newInfo instanceof ReferenceBook) {
            ((ReferenceBook) b).setPublisher(((ReferenceBook) newInfo).getPublisher());
        } else {
            // types differ: replace object while preserving list position
            int idx = bookList.indexOf(b);
            bookList.set(idx, newInfo);
        }
        return true;
    }

    // 4. Delete book by id
    public boolean deleteBookById(String id) {
        Book b = findBookById(id);
        if (b == null) return false;
        return bookList.remove(b);
    }

    // 5. Find book by id
    public Book findBookById(String id) {
        for (Book b : bookList) {
            if (b.getId().equalsIgnoreCase(id)) return b;
        }
        return null;
    }

    // 6. Display all books
    public void displayAllBooks() {
        if (bookList.isEmpty()) {
            System.out.println("Danh sách rỗng.");
            return;
        }
        for (Book b : bookList) {
            b.displayDetails();
        }
    }

    // 7. Find the most expensive book (by calculatePrice)
    public Book findMostExpensiveBook() {
        if (bookList.isEmpty()) return null;
        Book max = bookList.get(0);
        for (Book b : bookList) {
            if (b.calculatePrice() > max.calculatePrice()) {
                max = b;
            }
        }
        return max;
    }

    // 8. Count total number of TextBooks and ReferenceBooks separately
    public int countTextBooks() {
        int c = 0;
        for (Book b : bookList) if (b instanceof TextBook) c++;
        return c;
    }

    public int countReferenceBooks() {
        int c = 0;
        for (Book b : bookList) if (b instanceof ReferenceBook) c++;
        return c;
    }
}
