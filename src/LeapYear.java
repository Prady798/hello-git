import java.util.Scanner;
public class LeapYear {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int year = readFourDigitYear(scanner);

        if (isLeapYear(year)) {
            System.out.println(year + " is a Leap Year.");
        } else {
            System.out.println(year + " is not a Leap Year.");
        }

        scanner.close();
    }

    // Divisible by 4 and not by 100, OR divisible by 400
    private static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    // Keeps asking until the user enters a 4-digit year (1000 to 9999)
    private static int readFourDigitYear(Scanner scanner) {
        while (true) {
            System.out.print("Enter a year (4 digits): ");
            if (scanner.hasNextInt()) {
                int year = scanner.nextInt();
                if (year >= 1000 && year <= 9999) {
                    return year;
                }
                System.out.println("Please enter a 4-digit year (1000 to 9999).");
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // discard the invalid token
            }
        }
    }
}
