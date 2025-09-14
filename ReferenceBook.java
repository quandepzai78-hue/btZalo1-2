/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btZalo2OOPBOOK;
public class ReferenceBook extends Book {
    private String publisher;

    public ReferenceBook() {
        super();
    }

    public ReferenceBook(String id, String title, double basePrice, String publisher) {
        super(id, title, basePrice);
        this.publisher = publisher;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    // ReferenceBook: giá = basePrice * 1.2
    @Override
    public double calculatePrice() {
        return getBasePrice() * 1.2;
    }

    @Override
    public void displayDetails() {
        System.out.printf("ReferenceBook | ID: %s | Title: %s | Publisher: %s | BasePrice: %.2f | Price: %.2f%n",
                getId(), getTitle(), publisher, getBasePrice(), calculatePrice());
    }
}

