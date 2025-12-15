import java.util.Scanner;

public class DisasterReliefSystem {

    static Scanner scanner = new Scanner(System.in);

    static String[] centers = new String[50];
    static int centerCount = 0;

    static int foodStock = 500;
    static int waterStock = 1000;
    static int medicineStock = 300;

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n=== DISASTER RELIEF RESOURCE SYSTEM ===");
            System.out.println("1. Register Evacuation Center");
            System.out.println("2. View Centers");
            System.out.println("3. View Supply Inventory");
            System.out.println("4. Distribute Supplies");
            System.out.println("5. View Supply Shortages");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> registerCenter();
                case 2 -> viewCenters();
                case 3 -> viewInventory();
                case 4 -> distributeSupplies();
                case 5 -> checkShortages();
                case 6 -> System.out.println("System shutdown.");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 6);
    }

    // ===== REGISTER CENTER =====
    static void registerCenter() {
        System.out.print("Enter evacuation center name: ");
        String name = scanner.nextLine();
        centers[centerCount++] = name;
        System.out.println("Center registered successfully.");
    }

    // ===== VIEW CENTERS =====
    static void viewCenters() {
        if (centerCount == 0) {
            System.out.println("No centers registered.");
            return;
        }

        System.out.println("\n--- EVACUATION CENTERS ---");
        for (int i = 0; i < centerCount; i++) {
            System.out.println((i + 1) + ". " + centers[i]);
        }
    }

    // ===== VIEW INVENTORY =====
    static void viewInventory() {
        System.out.println("\n--- SUPPLY INVENTORY ---");
        System.out.println("Food Packs: " + foodStock);
        System.out.println("Water Bottles: " + waterStock);
        System.out.println("Medicine Kits: " + medicineStock);
    }

    // ===== DISTRIBUTE SUPPLIES =====
    static void distributeSupplies() {
        viewCenters();
        if (centerCount == 0) return;

        System.out.print("Select center number: ");
        int index = scanner.nextInt() - 1;

        if (index < 0 || index >= centerCount) {
            System.out.println("Invalid center selected.");
            return;
        }

        System.out.print("Food packs to distribute: ");
        int food = scanner.nextInt();
        System.out.print("Water bottles to distribute: ");
        int water = scanner.nextInt();
        System.out.print("Medicine kits to distribute: ");
        int med = scanner.nextInt();

        if (food > foodStock || water > waterStock || med > medicineStock) {
            System.out.println("❌ Not enough supplies available!");
            return;
        }

        foodStock -= food;
        waterStock -= water;
        medicineStock -= med;

        System.out.println("✅ Supplies distributed to " + centers[index]);
    }

    // ===== CHECK SHORTAGES =====
    static void checkShortages() {
        System.out.println("\n--- SUPPLY ALERT ---");

        if (foodStock < 100)
            System.out.println("⚠ Low Food Stock!");
        if (waterStock < 200)
            System.out.println("⚠ Low Water Stock!");
        if (medicineStock < 50)
            System.out.println("⚠ Low Medicine Stock!");

        if (foodStock >= 100 && waterStock >= 200 && medicineStock >= 50)
            System.out.println("All supplies are sufficient.");
    }
}
