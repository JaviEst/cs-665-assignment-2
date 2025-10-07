/*
 * Name: Javier Esteban de Celis
 * Date: 10/05/2025
 * File Name: DeliverySystemTest.java
 * Description: Test class for the delivery notification system.
 * Assignment #: 2
 * Course CS665
 */

import delivery.DeliveryRequest;
import delivery.Driver;
import delivery.Shop;
import org.junit.Test;
import org.junit.Assert;

public class DeliverySystemTest {

  @Test
  public void testDeliveryNotification() {
    // Create a shop
    Shop shop = new Shop("Electronics Store");

    // Create multiple drivers with different vehicle types
    Driver vanDriver = new Driver("John", "Van");
    Driver taxiDriver1 = new Driver("Sarah", "Taxi");
    Driver taxiDriver2 = new Driver("Mike", "Taxi");
    Driver scooterDriver1 = new Driver("Lisa", "Scooter");
    Driver scooterDriver2 = new Driver("Tom", "Scooter");

    // Register all drivers with the shop
    shop.registerObserver(vanDriver);
    shop.registerObserver(taxiDriver1);
    shop.registerObserver(taxiDriver2);
    shop.registerObserver(scooterDriver1);
    shop.registerObserver(scooterDriver2);

    // Create a delivery request - this will notify all drivers
    shop.createDeliveryRequest(
      "123 Main St, Boston, MA",
      "Large TV",
      50.00
  );

    // Test removing an observer
    shop.removeObserver(scooterDriver1);

    // Create another delivery request - this will notify all drivers except scooterDriver1
    shop.createDeliveryRequest(
      "456 Park Ave, Boston, MA",
      "Laptop",
      30.00
    );

    // Test driver availability
    taxiDriver1.setAvailable(false);

    // Create another delivery request - taxiDriver1 should not receive this notification
    shop.createDeliveryRequest(
      "789 Washington St, Boston, MA",
      "Smartphone",
      20.00
    );
  }

  @Test
  public void testDriverAvailabilityStatus() {
    // Test the driver availability functionality
    Driver driver = new Driver("Alice", "Van");
    
    // By default, driver should be available
    Assert.assertTrue("New driver should be available by default", driver.isAvailable());
    
    // Test setting driver as unavailable
    driver.setAvailable(false);
    Assert.assertFalse("Driver should be unavailable after setting status", driver.isAvailable());
    
    // Test setting driver back to available
    driver.setAvailable(true);
    Assert.assertTrue("Driver should be available after setting status back", driver.isAvailable());
  }

  @Test
  public void testDuplicateDriverRegistration() {
    Shop shop = new Shop("Grocery Store");
    Driver driver = new Driver("Bob", "Scooter");
    
    // Register the same driver twice
    shop.registerObserver(driver);
    shop.registerObserver(driver);
    
    // Create a delivery request
    shop.createDeliveryRequest(
      "321 Oak St, Boston, MA",
      "Groceries",
      25.00
    );
    
    // The driver should only receive one notification
    // (This is a visual test - you would see duplicate console output if it failed)
  }

  @Test
  public void testDeliveryRequestDetails() {
    // Test the creation and getters of DeliveryRequest
    String shopName = "Book Store";
    String address = "100 State St, Boston, MA";
    String description = "Philosophy Books";
    double price = 15.50;
    
    DeliveryRequest request = new DeliveryRequest(shopName, address, description, price);
    
    Assert.assertEquals("Shop name should match", shopName, request.getShopName());
    Assert.assertEquals("Delivery address should match", address, request.getDeliveryAddress());
    Assert.assertEquals("Product description should match", description, request.getProductDescription());
    Assert.assertEquals("Price should match", price, request.getPrice(), 0.001);
  }

  @Test
  public void testMultipleShopsNotification() {
    // Test that a driver can receive notifications from multiple shops
    Driver driver = new Driver("Carol", "Taxi");
    
    Shop shop1 = new Shop("Electronics Store");
    Shop shop2 = new Shop("Furniture Store");
    
    // Register the same driver with multiple shops
    shop1.registerObserver(driver);
    shop2.registerObserver(driver);
    
    // Create delivery requests from both shops
    shop1.createDeliveryRequest(
      "741 Pine St, Boston, MA",
      "Headphones",
      15.00
    );
    
    shop2.createDeliveryRequest(
      "852 Elm St, Boston, MA",
      "Office Chair",
      45.00
    );
    
    // The driver should receive notifications from both shops
    // (Visual verification through console output)
  }
}