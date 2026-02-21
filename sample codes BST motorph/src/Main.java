public class Main {
    public static void main(String[] args) {
        
        System.out.println("\n  MOTORPH INVENTORY MANAGEMENT SYSTEM \n");
        
        // create the inventory system
        InventoryBST inventory = new InventoryBST();
        
        // ADDING STOCK FROM MOTORPH DATA
        System.out.println("Loading MotorPH inventory data...\n");
        
        inventory.addStock("2/1/2023", "Old", "Honda", "142QVTSIUR", "On-hand");
        inventory.addStock("2/1/2023", "Old", "Honda", "PZCT1S00XE", "Sold");
        inventory.addStock("2/1/2023", "Old", "Honda", "4VBTV8YNM7", "Sold");
        inventory.addStock("2/1/2023", "Old", "Honda", "95AN3AWVF4", "On-hand");
        inventory.addStock("2/3/2023", "Old", "Kawasaki", "483QHIM661", "On-hand");
        inventory.addStock("2/3/2023", "Old", "Kymco", "SPHA17SSEE", "On-hand");
        inventory.addStock("2/3/2023", "Old", "Kymco", "0AV7SWGX93", "Sold");
        inventory.addStock("2/4/2023", "Old", "Kymco", "QMUB6UYLKL", "Sold");
        inventory.addStock("2/4/2023", "Old", "Honda", "V96GMTFFEI", "Sold");
        inventory.addStock("2/5/2023", "Old", "Kawasaki", "4J8UA0FMVY", "Sold");
        inventory.addStock("2/6/2023", "Old", "Honda", "TY5SU0WPDX", "On-hand");
        inventory.addStock("2/6/2023", "Old", "Suzuki", "9XUOUOJ2XZ", "On-hand");
        inventory.addStock("2/6/2023", "Old", "Kymco", "YUL4UTC4FU", "On-hand");
        inventory.addStock("2/7/2023", "Old", "Yamaha", "IDN93SI4KW", "Sold");
        inventory.addStock("2/8/2023", "Old", "Yamaha", "TMZCTALNDL", "Sold");
        inventory.addStock("3/1/2023", "New", "Suzuki", "NO8VW05PU9", "On-hand");
        inventory.addStock("3/1/2023", "New", "Yamaha", "NWIP2MQEIN", "Sold");
        inventory.addStock("3/3/2023", "New", "Kawasaki", "Z46VKPIJBY", "Sold");
        inventory.addStock("3/4/2023", "New", "Yamaha", "5NGI5UZ8T2", "On-hand");
        inventory.addStock("3/5/2023", "New", "Honda", "W2UYM0EIRS", "On-hand");
        
        System.out.println("\n All data loaded successfully!\n");
        
        // DEMONSTRATION OF ALL 4 OPERATIONS
        
        // 1. DISPLAY ALL
        System.out.println("\n DISPLAY ALL INVENTORY");
        inventory.displayAll();
        
        // 2. SEARCH
        System.out.println("\n SEARCH INVENTORY");
        inventory.searchByBrand("Honda");
        inventory.searchByStatus("On-hand");
        inventory.searchByEngineNumber("483QHIM661");
        
        // 3. SORT BY BRAND
        System.out.println("\n SORT BY BRAND");
        inventory.sortByBrand();
        inventory.displayAll();
        
        // 4. DELETE STOCK
        System.out.println("\n DELETE INCORRECT STOCK");
        inventory.deleteStock("PZCT1S00XE");  // Delete Honda
        inventory.deleteStock("FAKE123456");   // Try to delete non-existent
        inventory.displayAll();
        
        // Final Summary
        System.out.println("\n FINAL INVENTORY SUMMARY");
        System.out.println("\n Total motorcycles: " + inventory.getSize());
        System.out.println("\n All operations completed successfully!");
        System.out.println("\n END OF DEMONSTRATION \n");
    }
}
