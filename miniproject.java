import java.util.Scanner;

public class HotelSloteBookingSystem {

    static final int Slotes = 3; // 3 Slotes
    static final int Cars_PER_Slote = 5; // 5 Cars per Slote
    static boolean[][] Cars = new boolean[Slotes][Cars_PER_Slote]; // false = available, true = booked

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Welcome to the Rent your Car System!");
            System.out.println("1. View Available slotes and Rented Cars");
            System.out.println("2. Book a Slote for your car");
            System.out.println("3. Delete a booking");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    viewCars();
                    break;
                case 2:
                    bookSlote(scanner);
                    break;
                case 3:
                    deleteBooking(scanner);
                    break;
                case 4:
                    System.out.println("Thank you for using the Hotel Slote Booking System!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    private static void viewCars() {
        System.out.println("\nSlote Status:");
        for (int i = 0; i < Slotes; i++) {
            System.out.print("Slote " + (i + 1) + ": ");
            for (int j = 0; j < Cars_PER_Slote; j++) {
                if (Cars[i][j]) {
                    System.out.print("[Booked] ");
                } else {
                    System.out.print("[Available] ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    private static void bookSlote(Scanner scanner) {
        System.out.print("\nEnter the Slote number (1 to " + Slotes + "): ");
        int slotNumber = scanner.nextInt() - 1;

        if (slotNumber < 0 || slotNumber >= Slotes) {
            System.out.println("Invalid Slote number. Please try again.");
            return;
        }

        System.out.print("Enter the Place number (1 to " + Cars_PER_Slote + ") where you want to park: ");
        int carNumber = scanner.nextInt() - 1;

        if (carNumber < 0 || carNumber >= Cars_PER_Slote) {
            System.out.println("Invalid Place number. Please try again.");
            return;
        }

        if (Cars[slotNumber][carNumber]) {
            System.out.println("Sorry, that place is already booked.");
            return;
        }

        // Car condition input
        System.out.println("\nEnter Your car's condition to finalize renting:");
        System.out.println("Rate tire condition out of 10: ");
        int car_tire = scanner.nextInt();
        System.out.println("Rate Electronic component (AC, Sound, Digital screen, etc) condition out of 10: ");
        int car_elec = scanner.nextInt();
        System.out.println("Rate Car seat condition out of 10: ");
        int car_seat = scanner.nextInt();
        System.out.println("Rate overall performance out of 10: ");
        int car_performance = scanner.nextInt();

        if (car_tire >= 7 && car_elec >= 6 && car_seat >= 6 && car_performance >= 8) {
            Cars[slotNumber][carNumber] = true;
            System.out.println("Slote " + (slotNumber + 1) + ", Place " + (carNumber + 1) + " has been successfully booked!");
        } else {
            System.out.println("Car's condition not suitable for renting.");
        }
    }

    // Method to delete a booking
    private static void deleteBooking(Scanner scanner) {
        System.out.print("\nEnter the Slote number (1 to " + Slotes + ") of the booking to delete: ");
        int slotNumber = scanner.nextInt() - 1;

        if (slotNumber < 0 || slotNumber >= Slotes) {
            System.out.println("Invalid Slote number. Please try again.");
            return;
        }

        System.out.print("Enter the Place number (1 to " + Cars_PER_Slote + ") of the booking to delete: ");
        int carNumber = scanner.nextInt() - 1;

        if (carNumber < 0 || carNumber >= Cars_PER_Slote) {
            System.out.println("Invalid Place number. Please try again.");
            return;
        }

        if (Cars[slotNumber][carNumber]) {
            Cars[slotNumber][carNumber] = false;
            System.out.println("Booking at Slote " + (slotNumber + 1) + ", Place " + (carNumber + 1) + " has been successfully deleted!");// +1 in this line help get u back to user friendly index
        } else {
            System.out.println("That place is already available. No booking exists.");
        }
    }
}
