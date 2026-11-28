import java.util.Scanner;

public class Main {

    static void splitString(String str) {
        String[] parts = str.split("/");

        for (int i = 0; i < parts.length; i++) {
            System.out.println("Splitted string at index " + i + " is: " + parts[i]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");

        try {
            String str = sc.nextLine();

            if (str.length() <= 2) {
                throw new NullPointerException(
                    "String length is too short to split."
                );
            }

            splitString(str);

        } catch (NullPointerException e) {
            System.out.println("Exception: java.lang.NullPointerException: "
                    + e.getMessage());

        } finally {
            System.out.println("Inside finally block");
        }

        sc.close();
    }
}
