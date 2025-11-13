package task_5;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class InventoryServiceTest {
    @Test
    void testAddRetrieveProduct() {
        InventoryService service = new InventoryService();
        Product laptop = new Product("laptop", 500.00, "Electronics");
        service.addProduct(laptop);

        Product retrieved = service.getProductByCategory("Electronics");
        assertEquals("laptop", retrieved.getName());
    }

    @Test
    void tetsAddProductWhenInventoryClosed() {
        InventoryService service = new InventoryService();
        service.setInventoryOpen(false);
        service.addProduct(new Product("phone", 2000, "Electronics"));
        assertThrows(OutOfStockException.class, () -> service.getProductByCategory("Electronics"));
    }

    @Test
    void testOutOfStock() {
        InventoryService service = new InventoryService();
        assertThrows(OutOfStockException.class, () -> service.getProductByCategory("Books"));
    }

    @Test
    void testFilterByPrice() {
        InventoryService service = new InventoryService();
        Product laptop = new Product("Laptop", 50.00, "Electronics");
        Product phone = new Product("Phone", 1000.00, "Electronics");
        service.addProduct(laptop);
        service.addProduct(phone);
        List<Product> filtered = service.filterByPrice(100);
        assertEquals(1, filtered.size());
        assertEquals("Phone", filtered.get(0).getName());

    }
}
