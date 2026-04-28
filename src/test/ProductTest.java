package edu.uno.csci2830.inventoryapp;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductTest {
    @Test
    public void testProductNameIsStoredCorrectly() {
        Product product=new Product("VBucks",5,19.99);
        assertEquals("VBucks",product.getName());
    }
}