import java.util.Scanner;
public class book_store{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        int number_ofbooks_available = 50;
        double price_perbook = 50.0;
        double discount_rate = 0.10d;

        System.out.println("Number of books available: " + number_ofbooks_available);
        System.out.println("The price per book is: " + price_perbook);
        System.out.println("Buy more than 5 books and get a discount of 10%");
        System.out.println("Enter the number of books you want to purchase: ");
        int numberof_books = input.nextInt();

        if (numberof_books > number_ofbooks_available || numberof_books <= 0){
            System.out.println("Invalid input. Please enter a valid number of books.");
        
            input.close();
            return;
        }

        // Loop to print price and discount for each quantity
        for (int i = 1; i <= numberof_books; i++) {
            double total_price = i * price_perbook;
            double discount = 0.0;
            double final_price = total_price;
            if (i > 5) {
                discount = total_price * discount_rate;
                final_price = total_price - discount;
                System.out.println("Books: " + i + " | Total price: $" + total_price + " | Discount: $" + discount + " | Final price: $" + final_price);
            } else {
                System.out.println("Books: " + i + " | Total price: $" + total_price + " | No discount | Final price: $" + final_price);
            }
        }

        input.close();
    }
}