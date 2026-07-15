import java.util.Scanner;
import java.util.Random;

public class Table {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        int p = 0;
        while (true) {
            System.out.print("Enter array size (for PxP array):");
            if (scanner.hasNextInt()) {
                p = scanner.nextInt();
                if (p > 0) {
                    break;
                } else {
                    System.out.println("Error: Size must be greater than 0. Please try again.");
                }
            } else {
                System.out.println("Error: Invalid input. Please enter a valid integer.");
                scanner.next(); 
            }
        }
        int[][] table = new int[p][p];
        for (int i = 0; i < p; i++) {
            for (int j = 0; j < p; j++) {
                int randomIndex = random.nextInt(8); 
                table[i][j] = 2 + (randomIndex * 2);
            }
        }
        
        System.out.println("\nGenerated 2D array:");
        printTable(table, p, -1);
        
        int highlightNum = 0;
        while (true) {
            System.out.print("\nEnter a number to highlight (even number 2-16):");
            if (scanner.hasNextInt()) {
                highlightNum = scanner.nextInt();
                if (highlightNum >= 2 && highlightNum <= 16 && highlightNum % 2 == 0) {
                    break;
                } else {
                    System.out.println("Error: Number must be an EVEN integer between 2 and 16.");
                }
            } else {
                System.out.println("Error: Invalid input. Please enter a valid integer.");
                scanner.next(); 
            }
        }
        System.out.println("Array with " + highlightNum + " highlighted:");
        printTable(table, p, highlightNum);
        int occurrenceCount = 0;
        for (int i = 0; i < p; i++) {
            for (int j = 0; j < p; j++) {
                if (table[i][j] == highlightNum) {
                    occurrenceCount++;
                }
            }
        }
        System.out.println("\nNumber " + highlightNum + " appeared " + occurrenceCount + " time(s)");
        
        scanner.close();
    }
    private static void printTable(int[][] table, int p, int highlightNum) {
        System.out.print("     ");
        for (int j = 0; j < p; j++) {
            System.out.printf("%02d  ", j);
        }
        System.out.println();
        for (int i = 0; i < p; i++) {
            System.out.print("   +");
            for (int j = 0; j < p; j++) {
                System.out.print("----+");
            }
            System.out.println();
            System.out.printf("%02d |", i);
            for (int j = 0; j < p; j++) {
                int value = table[i][j];
                if (value == highlightNum) {
                    System.out.printf("[%2d]|", value);
                } else {
                    System.out.printf(" %2d |", value);
                }
            }
            System.out.println();
        }
        System.out.print("   +");
        for (int j = 0; j < p; j++) {
            System.out.print("----+");
        }
        System.out.println();
    }
}
