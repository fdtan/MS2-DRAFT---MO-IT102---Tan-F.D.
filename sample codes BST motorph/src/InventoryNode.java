public class InventoryNode {
    // motorcycle data fields
    String dateEntered;
    String stockLabel;
    String brand;
    String engineNumber;
    String status;
    
    // tree structure pointers
    InventoryNode left;
    InventoryNode right;
    
    // constructor - creates a new motorcycle node
    public InventoryNode(String dateEntered, String stockLabel, 
                         String brand, String engineNumber, String status) {
        this.dateEntered = dateEntered;
        this.stockLabel = stockLabel;
        this.brand = brand;
        this.engineNumber = engineNumber;
        this.status = status;
        this.left = null;
        this.right = null;
    }
}