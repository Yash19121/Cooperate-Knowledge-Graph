package com.example.corporategraph;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        KnowledgeGraphDAO dao = new KnowledgeGraphDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Corporate Knowledge Graph ===");
            System.out.println("1. Add Entity");
            System.out.println("2. View Entities");
            System.out.println("3. Update Entity");
            System.out.println("4. Delete Entity");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Type (e.g., Employee/Project/Department): ");
                    String type = sc.nextLine();
                    System.out.print("Enter Description: ");
                    String desc = sc.nextLine();
                    System.out.print("Related To (other entity name): ");
                    String related = sc.nextLine();
                    dao.insertEntity(new KnowledgeEntity(name, type, desc, related));
                }
                case 2 -> dao.listEntities();
                case 3 -> {
                    System.out.print("Enter Entity Name to Update: ");
                    String name = sc.nextLine();
                    System.out.print("Enter New Description: ");
                    String newDesc = sc.nextLine();
                    dao.updateEntity(name, newDesc);
                }
                case 4 -> {
                    System.out.print("Enter Entity Name to Delete: ");
                    String name = sc.nextLine();
                    dao.deleteEntity(name);
                }
                case 5 -> {
                    MongoUtil.closeConnection();
                    sc.close();
                    System.out.println("👋 Exiting Corporate Knowledge Graph...");
                    return;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
