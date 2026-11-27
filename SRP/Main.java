class BreadBaker {
    void bakerBread() {
        System.out.println("Baking bread...");
    }
}

class InventoryManager {
    void manageInventory() {
        System.out.println("Managing inventory..");
    }
}

class CustomerService {
    void serviceCustomer() {
        System.out.println("Serving customer...");
    }
}

public class Main {
    public static void main(String[] args) {
        BreadBaker baker = new BreadBaker();
        InventoryManager inventory = new InventoryManager();
        CustomerService service = new CustomerService();

        baker.bakerBread();
        inventory.manageInventory();
        service.serviceCustomer();
    }
}