/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btZalo2OOPBOOK;
public class TextBook extends Book {
    private String subject;

    public TextBook() {
        super();
    }

    public TextBook(String id, String title, double basePrice, String subject) {
        super(id, title, basePrice);
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    // TextBook: giá = basePrice * 1.1
    @Override
    public double calculatePrice() {
        return getBasePrice() * 1.1;
    }

    @Override
    public void displayDetails() {
        System.out.printf("TextBook | ID: %s | Title: %s | Subject: %s | BasePrice: %.2f | Price: %.2f%n",
                getId(), getTitle(), subject, getBasePrice(), calculatePrice());
    }
}
