import java.util.Scanner;

public class Util {
    private Scanner scanner;

    public Util(Scanner scanner) {
        this.scanner = scanner;
    }

    public int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Input tidak valid! " + prompt);
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        return value;
    }

    public int getIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.print("Input tidak valid! Masukkan angka: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    public double getDoubleInput() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Input tidak valid! Masukkan angka: ");
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }
}
