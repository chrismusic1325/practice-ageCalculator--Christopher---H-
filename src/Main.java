import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        int yearsUntil100 = 100 - age;

        System.out.println("You have " + yearsUntil100 + " years until you are 100 years old.");

        scanner.close();
    }
}