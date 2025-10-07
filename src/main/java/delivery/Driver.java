/*
 * Name: Javier Esteban de Celis
 * Date: 10/05/2025
 * File Name: Driver.java
 * Description: This file represents a driver who can receive delivery requests.
 * Assignment #: 2
 * Course CS665
 */

package delivery;

import interfaces.DeliveryObserver;

/**
 * Represents a driver in the system who can receive delivery requests.
 * Implements the DeliveryObserver interface to receive updates about new delivery requests.
 */
public class Driver implements DeliveryObserver {
  private String name;
  private String vehicleType;
  private boolean available;

  /**
   * Constructor for Driver.
   *
   * @param name The name of the driver
   * @param vehicleType The type of vehicle (e.g., "Van", "Taxi", "Scooter")
   */
  public Driver(String name, String vehicleType) {
    this.name = name;
    this.vehicleType = vehicleType;
    this.available = true;
  }

  /**
   * Update method called when a delivery request is available.
   *
   * @param request The delivery request details
   */
  @Override
  public void update(DeliveryRequest request) {
    if (available) {
      System.out.println(
          String.format("[%s - %s] Received delivery request: %s -> %s (Price: $%.2f)",
                        name,
                        vehicleType,
                        request.getShopName(),
                        request.getDeliveryAddress(),
                        request.getPrice()
        )
      );
    }
  }

  /*
   * Get the name of the driver.
   * 
   * @return The name of the driver
   */
  public String getName() {
    return name;
  }

  /*
   * Get the type of vehicle.
   * 
   * @return The type of vehicle
   */
  public String getVehicleType() {
    return vehicleType;
  }

  /*
   * Check if the driver is available.
   * 
   * @return True if the driver is available, false otherwise
   */
  public boolean isAvailable() {
    return available;
  }

  /*
   * Set the availability of the driver.
   * 
   * @param available The new availability status
   */
  public void setAvailable(boolean available) {
    this.available = available;
  }
}