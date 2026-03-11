import java.util.*;
import java.time.LocalDate;

public class MovieTicketDSA {

    static String RS = "₹";

    static String movies[] = {"Avengers", "Avatar", "SpiderMan", "Inception", "Batman"};
    static int prices[] = {200, 250, 180, 220, 190};

    static String theatres[] = {"PVR Cinemas", "INOX", "Cinepolis"};

    static String timings[] = {"10:00 AM", "2:00 PM", "6:00 PM", "9:30 PM"};

    static String seats[] = {"A1","A2","A3","A4","A5","B1","B2","B3","B4","B5"};

    static Queue<String> bookingQueue = new LinkedList<>();
    static Stack<String> paymentStack = new Stack<>();
    static Stack<String> cancelStack = new Stack<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== Movie Ticket Booking System =====");
            System.out.println("1. View Movies");
            System.out.println("2. Search Movie");
            System.out.println("3. Sort Movies by Price");
            System.out.println("4. Book Ticket");
            System.out.println("5. View Booking Queue");
            System.out.println("6. View Payment History");
            System.out.println("7. Cancel Ticket");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1: displayMovies(); break;
                case 2: searchMovie(); break;
                case 3: sortMovies(); break;
                case 4: bookTicket(); break;
                case 5: System.out.println("Booking Queue: " + bookingQueue); break;
                case 6: System.out.println("Payment History: " + paymentStack); break;
                case 7: cancelTicket(); break;

            }

        } while(choice != 8);

        System.out.println("Thank you!");

    }

    static void displayMovies() {

        System.out.println("\nAvailable Movies:");

        for(int i=0;i<movies.length;i++) {
            System.out.println((i+1) + ". " + movies[i] + " - " + RS + prices[i]);
        }

    }

    static void searchMovie() {

        sc.nextLine();
        System.out.print("Enter movie name: ");
        String name = sc.nextLine();

        boolean found = false;

        for(int i=0;i<movies.length;i++) {

            if(movies[i].equalsIgnoreCase(name)) {

                System.out.println("Movie Found: " + movies[i] + " Price: " + RS + prices[i]);
                found = true;
                break;

            }

        }

        if(!found)
            System.out.println("Movie not found");

    }

    static void sortMovies() {

        for(int i=0;i<prices.length;i++) {

            for(int j=0;j<prices.length-i-1;j++) {

                if(prices[j] > prices[j+1]) {

                    int temp = prices[j];
                    prices[j] = prices[j+1];
                    prices[j+1] = temp;

                    String tempMovie = movies[j];
                    movies[j] = movies[j+1];
                    movies[j+1] = tempMovie;

                }

            }

        }

        System.out.println("Movies sorted by price");

    }

    static void bookTicket() {

        displayMovies();

        System.out.print("Select movie number: ");
        int movieChoice = sc.nextInt();

        System.out.println("\nSelect Theatre:");
        for(int i=0;i<theatres.length;i++) {
            System.out.println((i+1) + ". " + theatres[i]);
        }

        int theatreChoice = sc.nextInt();

        System.out.println("\nSelect Show Time:");
        for(int i=0;i<timings.length;i++) {
            System.out.println((i+1) + ". " + timings[i]);
        }

        int timeChoice = sc.nextInt();

        System.out.println("\nSelect Date:");

        LocalDate today = LocalDate.now();

        for(int i=0;i<7;i++) {

            LocalDate date = today.plusDays(i);

            System.out.println((i+1) + ". " + date);

        }

        int dateChoice = sc.nextInt();
        LocalDate selectedDate = today.plusDays(dateChoice-1);

        System.out.println("\nSelect Seat:");
        for(int i=0;i<seats.length;i++) {
            System.out.println((i+1) + ". " + seats[i]);
        }

        int seatChoice = sc.nextInt();

        int total = prices[movieChoice-1];

        System.out.println("Total Amount: " + RS + total);

        System.out.println("\nSelect Payment Method");
        System.out.println("1. UPI");
        System.out.println("2. Card");

        int pay = sc.nextInt();
        sc.nextLine();

        if(pay == 1){

            System.out.print("Enter UPI ID: ");
            String upi = sc.nextLine();
            System.out.println("Payment successful via UPI (" + upi + ")");

        }

        else if(pay == 2){

            System.out.print("Enter Card Number: ");
            String card = sc.nextLine();
            System.out.println("Payment successful via Card ending with " + card.substring(card.length()-4));

        }

        else{

            System.out.println("Invalid payment method");
            return;

        }

        String booking = movies[movieChoice-1] + " | " +
                theatres[theatreChoice-1] + " | " +
                timings[timeChoice-1] + " | " +
                selectedDate + " | Seat " + seats[seatChoice-1];

        bookingQueue.add(booking);
        paymentStack.push(booking + " " + RS + total);

        System.out.println("\n========= MOVIE TICKET =========");
        System.out.println("Movie    : " + movies[movieChoice-1]);
        System.out.println("Theatre  : " + theatres[theatreChoice-1]);
        System.out.println("Date     : " + selectedDate);
        System.out.println("Time     : " + timings[timeChoice-1]);
        System.out.println("Seat     : " + seats[seatChoice-1]);
        System.out.println("Amount   : " + RS + total);
        System.out.println("================================");

    }

    static void cancelTicket(){

        if(bookingQueue.isEmpty()){

            System.out.println("No bookings to cancel.");
            return;

        }

        String cancelled = bookingQueue.poll();

        cancelStack.push(cancelled);

        System.out.println("Ticket Cancelled: " + cancelled);

    }

}