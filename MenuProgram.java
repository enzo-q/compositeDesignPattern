public class MenuProgram {
    public static void main(String[] args) {
        // Step 1: Create Leaves
        MenuComponent burger = new MenuItem("Classic Burger", 250.00);
        MenuComponent fries = new MenuItem("Large Fries", 85.00);
        MenuComponent soda = new MenuItem("Root Beer", 60.00);

        // Step 2: Create Sub-Composite
        MenuCategory barkadaMeal = new MenuCategory("--- BARKADA SOLO MEAL ---");
        barkadaMeal.add(burger);
        barkadaMeal.add(fries);
        barkadaMeal.add(soda);

        // Step 3: Create Leaf
        MenuComponent sundae = new MenuItem("Vanilla Sundae", 45.00);

        // Step 4: Create Top-Composite
        MenuCategory mainMenu = new MenuCategory("--- MAIN MENU ---\n");
        mainMenu.add(barkadaMeal);
        mainMenu.add(sundae);

        // Step 5: Test Print and Price Calculation
        mainMenu.print();
        System.out.println("\n=========================");
        System.out.printf("Total Menu Value: P%.2f%n", mainMenu.getPrice());
    }
}