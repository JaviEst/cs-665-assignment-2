/*
 * Name: Javier Esteban de Celis
 * Date: 10/05/2025
 * File Name: DeliveryRequest.java
 * Description: This file represents a delivery request in the system.
 * Assignment #: 2
 * Course CS665
 */

package delivery;

/**
 * Represents a delivery request in the system.
 */
public class DeliveryRequest {
  private String shopName;
  private String deliveryAddress;
  private String productDescription;
  private double price;

  /**
   * Constructor for DeliveryRequest.
   *
   * @param shopName The name of the shop making the request
   * @param deliveryAddress The delivery destination address
   * @param productDescription Description of the product to be delivered
   * @param price The price of the delivery
   */
  public DeliveryRequest(String shopName,
                         String deliveryAddress,
                         String productDescription,
                         double price) {
    this.shopName = shopName;
    this.deliveryAddress = deliveryAddress;
    this.productDescription = productDescription;
    this.price = price;
  }

  /**
   * Gets the name of the shop.
   * 
   * @retunn The name of the shop
   */
  public String getShopName() {
    return shopName;
  }

  /**
   * Gets the delivery address.
   * 
   * @return The delivery address
   */
  public String getDeliveryAddress() {
    return deliveryAddress;
  }

  /**
   * Gets the product description.
   * 
   * @return The product description
   */
  public String getProductDescription() {
    return productDescription;
  }

  /**
   * Gets the price of the delivery.
   * 
   * @return The price of the delivery
   */
  public double getPrice() {
    return price;
  }

  /*
   * Override toString for better readability when printing DeliveryRequest objects
   * 
   * @return String representation of the DeliveryRequest
   */
  @Override
  public String toString() {
    return "DeliveryRequest{"
           + "shopName='" + shopName + '\''
           + ", deliveryAddress='" + deliveryAddress + '\''
           + ", productDescription='" + productDescription + '\''
           + ", price=" + price + '}';
  }
}