import java.util.Scanner;

public class YearChecker {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int year;

        System.out.print("Enter year: ");
        year = input.nextInt();

        if (year <= 0) {
            System.out.println("Invalid Year");
        }
        else if (year % 400 == 0 ||
                (year % 4 == 0 && year % 100 != 0)) {

            System.out.println("Leap Year");
        }
        else {
            System.out.println("Common Year");
        }

        input.close();
    }
}

