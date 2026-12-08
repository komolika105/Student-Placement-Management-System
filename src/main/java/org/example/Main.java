
package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== STUDENT PLACEMENT MANAGEMENT =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Add Company");
            System.out.println("7. View Companies");
            System.out.println("8. Record Placement");
            System.out.println("9. View Placements");
            System.out.println("10. Placement Statistics");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.println("Add Student");
                    break;
                case 2:
                    System.out.println("View Students");
                    break;
                case 3:
                    System.out.println("Search Student");
                    break;
                case 4:
                    System.out.println("Update Student");
                    break;
                case 5:
                    System.out.println("Delete Student");
                    break;
                case 6:
                    System.out.println("Add Company");
                    break;
                case 7:
                    System.out.println("View Companies");
                    break;
                case 8:
                    System.out.println("Record Placement");
                    break;
                case 9:
                    System.out.println("View Placements");
                    break;
                case 10:
                    System.out.println("Placement Statistics");
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
