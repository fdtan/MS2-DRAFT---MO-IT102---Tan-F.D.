import java.util.ArrayList;
import java.util.List;

public class InventoryBST {
    private InventoryNode root;
    private int size;
    
    // constructor
    public InventoryBST() {
        this.root = null;
        this.size = 0;
    }
    
    //OPERATION 1: ADD NEW STOCK 
    
    public void addStock(String dateEntered, String stockLabel, 
                         String brand, String engineNumber, String status) {
        InventoryNode newNode = new InventoryNode(dateEntered, stockLabel, 
                                                   brand, engineNumber, status);
        
        if (root == null) {
            root = newNode;
            size++;
            System.out.println("Added " + engineNumber + " as root");
            return;
        }
        
        insertRecursive(root, newNode);
        size++;
        System.out.println("Added " + engineNumber + " to tree");
    }
    
    private void insertRecursive(InventoryNode current, InventoryNode newNode) {
        if (newNode.engineNumber.compareTo(current.engineNumber) < 0) {
            if (current.left == null) {
                current.left = newNode;
            } else {
                insertRecursive(current.left, newNode);
            }
        } else {
            if (current.right == null) {
                current.right = newNode;
            } else {
                insertRecursive(current.right, newNode);
            }
        }
    }
    
    //OPERATION 2: DELETE STOCK
    
    public boolean deleteStock(String engineNumber) {
        if (root == null) {
            System.out.println("Error: Inventory is empty");
            return false;
        }
        
        int initialSize = size;
        root = deleteRecursive(root, engineNumber);
        
        if (size < initialSize) {
            System.out.println("Deleted " + engineNumber);
            return true;
        } else {
            System.out.println("Not found: " + engineNumber);
            return false;
        }
    }
    
    private InventoryNode deleteRecursive(InventoryNode current, String engineNumber) {
        if (current == null) return null;
        
        int comparison = engineNumber.compareTo(current.engineNumber);
        
        if (comparison < 0) {
            current.left = deleteRecursive(current.left, engineNumber);
        } else if (comparison > 0) {
            current.right = deleteRecursive(current.right, engineNumber);
        } else {
            // Found the node - handle three cases
            if (current.left == null) {
                size--;
                return current.right;
            }
            if (current.right == null) {
                size--;
                return current.left;
            }
            
            // two children - find successor
            InventoryNode successor = findMin(current.right);
            current.engineNumber = successor.engineNumber;
            current.brand = successor.brand;
            current.status = successor.status;
            current.dateEntered = successor.dateEntered;
            current.stockLabel = successor.stockLabel;
            current.right = deleteRecursive(current.right, successor.engineNumber);
        }
        
        return current;
    }
    
    private InventoryNode findMin(InventoryNode node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }
    
    // OPERATION 3: SORT BY BRAND
    
    public void sortByBrand() {
        List<InventoryNode> list = new ArrayList<>();
        inOrderTraversal(root, list);
        
        InventoryNode[] array = list.toArray(new InventoryNode[0]);
        mergeSort(array, 0, array.length - 1);
        
        System.out.println("Sorted by brand:");
        for (InventoryNode node : array) {
            System.out.println(node.brand + " - " + node.engineNumber + " - " + node.status);
        }
    }
    
    private void inOrderTraversal(InventoryNode node, List<InventoryNode> list) {
        if (node == null) return;
        
        inOrderTraversal(node.left, list);
        list.add(node);
        inOrderTraversal(node.right, list);
    }
    
    private void mergeSort(InventoryNode[] array, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(array, left, mid);
            mergeSort(array, mid + 1, right);
            merge(array, left, mid, right);
        }
    }
    
    private void merge(InventoryNode[] array, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        
        InventoryNode[] L = new InventoryNode[n1];
        InventoryNode[] R = new InventoryNode[n2];
        
        for (int i = 0; i < n1; i++) 
            L[i] = array[left + i];
        for (int j = 0; j < n2; j++) 
            R[j] = array[mid + 1 + j];
        
        int i = 0, j = 0, k = left;
        
        while (i < n1 && j < n2) {
            if (L[i].brand.compareTo(R[j].brand) <= 0) {
                array[k++] = L[i++];
            } else {
                array[k++] = R[j++];
            }
        }
        
        while (i < n1) array[k++] = L[i++];
        while (j < n2) array[k++] = R[j++];
    }
    
    //OPERATION 4: SEARCH INVENTORY 
    
    // search by engine number (BST search - O(log n))
    public InventoryNode searchByEngineNumber(String engineNumber) {
        return searchRecursive(root, engineNumber);
    }
    
    private InventoryNode searchRecursive(InventoryNode current, String engineNumber) {
        if (current == null) {
            return null;
        }
        
        int comparison = engineNumber.compareTo(current.engineNumber);
        
        if (comparison == 0) {
            return current;
        } else if (comparison < 0) {
            return searchRecursive(current.left, engineNumber);
        } else {
            return searchRecursive(current.right, engineNumber);
        }
    }
    
    // search by brand (full tree traversal - O(n))
    public void searchByBrand(String brand) {
        List<InventoryNode> results = new ArrayList<>();
        searchByBrandRecursive(root, brand, results);
        
        System.out.println("\nFound " + results.size() + " " + brand + " motorcycle(s):");
        for (InventoryNode node : results) {
            System.out.println("  " + node.engineNumber + " - " + node.status);
        }
    }
    
    private void searchByBrandRecursive(InventoryNode node, String brand, 
                                        List<InventoryNode> results) {
        if (node == null) return;
        
        searchByBrandRecursive(node.left, brand, results);
        
        if (node.brand.equalsIgnoreCase(brand)) {
            results.add(node);
        }
        
        searchByBrandRecursive(node.right, brand, results);
    }
    
    // search by status (full tree traversal - O(n))
    public void searchByStatus(String status) {
        List<InventoryNode> results = new ArrayList<>();
        searchByStatusRecursive(root, status, results);
        
        System.out.println("\nFound " + results.size() + " motorcycle(s) with status: " + status);
        for (InventoryNode node : results) {
            System.out.println("  " + node.brand + " - " + node.engineNumber);
        }
    }
    
    private void searchByStatusRecursive(InventoryNode node, String status, 
                                         List<InventoryNode> results) {
        if (node == null) return;
        
        searchByStatusRecursive(node.left, status, results);
        
        if (node.status.equalsIgnoreCase(status)) {
            results.add(node);
        }
        
        searchByStatusRecursive(node.right, status, results);
    }
    
    // helper methods
    
    public void displayAll() {
        if (root == null) {
            System.out.println("Inventory is empty");
            return;
        }
        
        System.out.println("\n" + "=".repeat(80));
        System.out.println("MOTORPH INVENTORY (" + size + " motorcycles)");
        System.out.println("=".repeat(80));
        System.out.println(String.format("%-15s | %-10s | %-10s | %-12s | %-10s", 
                         "ENGINE #", "BRAND", "LABEL", "DATE", "STATUS"));
        System.out.println("-".repeat(80));
        
        displayInOrderRecursive(root);
        
        System.out.println("=".repeat(80) + "\n");
    }
    
    private void displayInOrderRecursive(InventoryNode node) {
        if (node == null) return;
        
        displayInOrderRecursive(node.left);
        System.out.println(String.format("%-15s | %-10s | %-10s | %-12s | %-10s",
                         node.engineNumber, node.brand, node.stockLabel, 
                         node.dateEntered, node.status));
        displayInOrderRecursive(node.right);
    }
    
    public int getSize() {
        return size;
    }
}