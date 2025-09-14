/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btZalo2OOPBOOK;
import java.util.Scanner;

public class Processor {
    private static final Scanner sc = new Scanner(System.in);
    private static final BookList store = new BookList();

    public static void main(String[] args) {
        int choice;
        do {
            showMenu();
            choice = readInt("Chọn (0 thoát): ");
            switch (choice) {
                case 1 -> addNewTextBook();
                case 2 -> addNewReferenceBook();
                case 3 -> updateBookById();
                case 4 -> deleteBookById();
                case 5 -> findBookById();
                case 6 -> store.displayAllBooks();
                case 7 -> findMostExpensive();
                case 8 -> countBooks();
                case 0 -> System.out.println("Thoát chương trình. Bye!");
                default -> System.out.println("Lựa chọn không hợp lệ.");
            }
            System.out.println();
        } while (choice != 0);
    }

    private static void showMenu() {
        System.out.println("=== BOOK MANAGEMENT ===");
        System.out.println("1. Add new TextBook");
        System.out.println("2. Add new ReferenceBook");
        System.out.println("3. Update book by id");
        System.out.println("4. Delete book by id");
        System.out.println("5. Find book by id");
        System.out.println("6. Display all books");
        System.out.println("7. Find the most expensive book");
        System.out.println("8. Count TextBooks & ReferenceBooks");
        System.out.println("0. Exit");
    }

    private static void addNewTextBook() {
        System.out.println("== Add TextBook ==");
        String id = readStr("ID: ");
        if (store.findBookById(id) != null) {
            System.out.println("ID đã tồn tại. Hủy.");
            return;
        }
        String title = readStr("Title: ");
        double basePrice = readDouble("Base price: ");
        String subject = readStr("Subject: ");
        TextBook tb = new TextBook(id, title, basePrice, subject);
        store.addTextBook(tb);
        System.out.println("Thêm TextBook thành công.");
    }

    private static void addNewReferenceBook() {
        System.out.println("== Add ReferenceBook ==");
        String id = readStr("ID: ");
        if (store.findBookById(id) != null) {
            System.out.println("ID đã tồn tại. Hủy.");
            return;
        }
        String title = readStr("Title: ");
        double basePrice = readDouble("Base price: ");
        String publisher = readStr("Publisher: ");
        ReferenceBook rb = new ReferenceBook(id, title, basePrice, publisher);
        store.addReferenceBook(rb);
        System.out.println("Thêm ReferenceBook thành công.");
    }

    private static void updateBookById() {
        System.out.println("== Update book ==");
        String id = readStr("Nhập ID cần update: ");
        Book old = store.findBookById(id);
        if (old == null) {
            System.out.println("Không tìm thấy ID.");
            return;
        }
        System.out.println("Tìm thấy: ");
        old.displayDetails();
        System.out.println("Nhập thông tin mới (để nguyên gõ enter) :");

        String newTitle = readStrAllowEmpty("New Title (enter để giữ nguyên): ");
        Double newBasePrice = readDoubleAllowEmpty("New BasePrice (enter để giữ nguyên): ");

        if (old instanceof TextBook) {
            String newSubject = readStrAllowEmpty("New Subject (enter để giữ nguyên): ");
            TextBook nb = new TextBook();
            nb.setId(id);
            nb.setTitle(newTitle.isEmpty() ? old.getTitle() : newTitle);
            nb.setBasePrice(newBasePrice == null ? old.getBasePrice() : newBasePrice);
            ((TextBook) nb).setSubject(newSubject.isEmpty() ? ((TextBook) old).getSubject() : newSubject);
            store.updateBookById(id, nb);
        } else if (old instanceof ReferenceBook) {
            String newPublisher = readStrAllowEmpty("New Publisher (enter để giữ nguyên): ");
            ReferenceBook nb = new ReferenceBook();
            nb.setId(id);
            nb.setTitle(newTitle.isEmpty() ? old.getTitle() : newTitle);
            nb.setBasePrice(newBasePrice == null ? old.getBasePrice() : newBasePrice);
            ((ReferenceBook) nb).setPublisher(newPublisher.isEmpty() ? ((ReferenceBook) old).getPublisher() : newPublisher);
            store.updateBookById(id, nb);
        } else {
            // generic Book (shouldn't happen)
            Book nb = new Book(id, newTitle.isEmpty() ? old.getTitle() : newTitle,
                    newBasePrice == null ? old.getBasePrice() : newBasePrice) {
                @Override
                public void displayDetails() {
                    System.out.println("Generic book");
                }

                @Override
                public double calculatePrice() {
                    return getBasePrice();
                }
            };
            store.updateBookById(id, nb);
        }
        System.out.println("Cập nhật xong.");
    }

    private static void deleteBookById() {
        System.out.println("== Delete book ==");
        String id = readStr("ID cần xóa: ");
        boolean ok = store.deleteBookById(id);
        System.out.println(ok ? "Xóa thành công." : "Không tìm thấy ID.");
    }

    private static void findBookById() {
        System.out.println("== Find book ==");
        String id = readStr("ID: ");
        Book b = store.findBookById(id);
        if (b == null) System.out.println("Không tìm thấy.");
        else b.displayDetails();
    }

    private static void findMostExpensive() {
        Book b = store.findMostExpensiveBook();
        if (b == null) System.out.println("Danh sách rỗng.");
        else {
            System.out.println("Sách đắt nhất:");
            b.displayDetails();
        }
    }

    private static void countBooks() {
        int t = store.countTextBooks();
        int r = store.countReferenceBooks();
        System.out.printf("TextBooks: %d | ReferenceBooks: %d%n", t, r);
    }

    // ---------- Utility input helpers ----------
    private static String readStr(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static String readStrAllowEmpty(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (Exception ex) {
                System.out.println("Nhập số hợp lệ.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                return Double.parseDouble(s);
            } catch (Exception ex) {
                System.out.println("Nhập số hợp lệ (vd: 120.5).");
            }
        }
    }

    private static Double readDoubleAllowEmpty(String prompt) {
        System.out.print(prompt);
        String s = sc.nextLine().trim();
        if (s.isEmpty()) return null;
        try {
            return Double.parseDouble(s);
        } catch (Exception ex) {
            System.out.println("Giá trị không hợp lệ, giữ nguyên.");
            return null;
        }
    }
}
