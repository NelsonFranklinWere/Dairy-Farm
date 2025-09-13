package dairyfarm;

import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        FarmManager manager = new FarmManager();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- Dairy Farm Management System ---");
            System.out.println("1. Add Cattle");
            System.out.println("2. View All Cattle");
            System.out.println("3. Update Cattle");
            System.out.println("4. Delete Cattle");
            System.out.println("5. Record Milk Production");
            System.out.println("6. View Milk Records by Cattle");
            System.out.println("7. View All Milk Records");
            System.out.println("8. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter cattle name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter breed: ");
                    String breed = scanner.nextLine();
                    System.out.print("Enter age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();
                    manager.addCattle(name, breed, age);
                    System.out.println("Cattle added successfully.");
                    break;
                case 2:
                    List<Cattle> cattleList = manager.getAllCattle();
                    if (cattleList.isEmpty()) {
                        System.out.println("No cattle found.");
                    } else {
                        for (Cattle c : cattleList) {
                            System.out.println(c);
                        }
                    }
                    break;
                case 3:
                    System.out.print("Enter cattle ID to update: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter new name: ");
                    String newName = scanner.nextLine();
                    System.out.print("Enter new breed: ");
                    String newBreed = scanner.nextLine();
                    System.out.print("Enter new age: ");
                    int newAge = scanner.nextInt();
                    scanner.nextLine();
                    if (manager.updateCattle(updateId, newName, newBreed, newAge)) {
                        System.out.println("Cattle updated successfully.");
                    } else {
                        System.out.println("Cattle not found.");
                    }
                    break;
                case 4:
                    System.out.print("Enter cattle ID to delete: ");
                    int deleteId = scanner.nextInt();
                    scanner.nextLine();
                    if (manager.deleteCattle(deleteId)) {
                        System.out.println("Cattle deleted successfully.");
                    } else {
                        System.out.println("Cattle not found.");
                    }
                    break;
                case 5:
                    System.out.print("Enter cattle ID: ");
                    int cattleId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter date (YYYY-MM-DD): ");
                    String dateStr = scanner.nextLine();
                    LocalDate date = LocalDate.parse(dateStr);
                    System.out.print("Enter milk quantity (liters): ");
                    double qty = scanner.nextDouble();
                    scanner.nextLine();
                    manager.addMilkRecord(cattleId, date, qty);
                    System.out.println("Milk record added.");
                    break;
                case 6:
                    System.out.print("Enter cattle ID: ");
                    int milkCattleId = scanner.nextInt();
                    scanner.nextLine();
                    List<MilkRecord> records = manager.getMilkRecordsByCattleId(milkCattleId);
                    if (records.isEmpty()) {
                        System.out.println("No milk records found for this cattle.");
                    } else {
                        for (MilkRecord r : records) {
                            System.out.println(r);
                        }
                    }
                    break;
                case 7:
                    List<MilkRecord> allRecords = manager.getAllMilkRecords();
                    if (allRecords.isEmpty()) {
                        System.out.println("No milk records found.");
                    } else {
                        for (MilkRecord r : allRecords) {
                            System.out.println(r);
                        }
                    }
                    break;
                case 8:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
} 