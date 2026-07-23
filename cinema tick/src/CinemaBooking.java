import java.util.Scanner;

public class CinemaBooking {
    static char[][] seats = new char[5][6];
    static String[] movieNames = {"Superman", "Avatar", "Minecraft", "Inside Out", "F1"};
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        initializeSeats();

        int choice;
        do {
            showMenu();
            choice = sc.nextInt();

            switch (choice) {
                case 1: displaySeats(); break;
                case 2: bookSeat(); break;
                case 3: cancelBooking(); break;
                case 4: showMovies(); break;
                case 5: showSeatCounts(); break;
                case 0: System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid option."); System.out.println("************************ ");
            }
        } while (choice != 0);
    }

    // بنخلي كل الكراسي قيمتها 0 في الاول علشان هو لسه مخدش اي action و كل الكراسي يعتبر مش محجوزه
    static void initializeSeats() {
        for (int i = 0; i < 5 ; i++){
            for(int j = 0; j < 6 ; j++){
                seats[i][j] = '0';
            }
        }
    }

    static void showMenu() {
        System.out.println("1. Display Seats");
        System.out.println("2. Book Seat");
        System.out.println("3. Cancel Booking");
        System.out.println("4. Show all movies");
        System.out.println("5. Show available/booked seats");
        System.out.println("0. Exit");
        System.out.print("Choose: ");
    }

    // 0 = not used , X = used
    static void displaySeats() {
        System.out.println("\n--- Seat Layout ---");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 6; j++) {
                System.out.print(seats[i][j] + " "); // ال "" دي علشان المنظر مش اكتر
            }
            System.out.println(); // علشان نروح ل السطر التاني و ميكونوش كلهم جنب بعض
        }
    }


    static void bookSeat() {
        System.out.print("Enter seat (exp : 12 = row 1 , col 2 ): ");
        int input = sc.nextInt();
        int row = input / 10; // دي طريقه اقدر اخد منها الرقم الاول و التاني من غير ما اخليه ياخد 2 actions في نفس الوقت ممكن بس يكتب 12 بدل ما يكتب 1 مره و 2 مره تانيه
        int col = input % 10;
        if (!isValidSeat(row, col)) {
            System.out.println("Invalid Seat.");
            return;
        }

        if (seats[row - 1][col - 1] == 'X') {
            System.out.println("That seat is already booked.");
        } else {
            seats[row - 1][col - 1] = 'X';
            System.out.println("Seat " + input + " booked successfully!");
        }


    }
    // نفس فكرت الي فوق بس بدل ما بنخلي الكورسي عليه X بنشيلها و بنرجع ال 0
    static void cancelBooking() {
        System.out.print("Enter seat to cancel (exp : 12 = row 1 , col 2 ): ");
        int input = sc.nextInt();
        int row = input / 10; // نفس فكرت الي فوق
        int col = input % 10;

        if (!isValidSeat(row, col)) {
            System.out.println("Invalid Seat.");
            return;
        }

        if (seats[row - 1][col - 1] == 'O' && isValidSeat(row,col)) {
            System.out.println("That seat is not currently booked.");
        } else {
            seats[row - 1][col - 1] = 'O';
            System.out.println("Booking for seat " + input + " cancelled.");
        }
    }

    static boolean isValidSeat(int row, int col) {
        if (row < 1 || row > 5) return false;
        if (col < 1 || col > 6) return false;
        return true;
    }

    static void showMovies() {
        System.out.println("\n ---Show movies--- ");
        for (int i = 0; i < movieNames.length; i++){  // استعملنا ال movie.length علشان هي بتكون دايما اكبر من ال array.index با واحد
            System.out.println((i+1)+". "+movieNames[i]);
        }
        System.out.println("************************ ");
    }

    // هنا علشان نعد ال x و ال 0
    static void showSeatCounts() {
        int booked = 0;
        int available = 0;

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 6; j++) {
                if (seats[i][j] == 'X') {
                    booked++;
                } else {
                    available++;
                }
            }
        }
        int totalSeats = 5 * 6;
        double percentBooked = (double) booked / totalSeats * 100;

        System.out.println("\n--- Seat Summary ---");
        System.out.println("Booked seats: " + booked);
        System.out.println("Available seats: " + available);
        System.out.printf("percent of seats booked: %.1f%%\n", percentBooked);

        if (percentBooked > 80) {
            System.out.println("Almost Full");
        }
        System.out.println("************************ ");

    }
}

