/*
 * Name: Javier Esteban de Celis
 * Date: 10/05/2025
 * File Name: Shop.java
 * Description: This file represents a shop that can create and broadcast delivery requests.
 * Assignment #: 2
 * Course CS665
 */

package delivery;

import interfaces.DeliveryObserver;
import interfaces.DeliverySubject;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a shop in the system that can create and broadcast delivery requests.
 * Implements the DeliverySubject interface to manage observers (drivers).
 */
public class Shop implements DeliverySubject {
  private String name;
  private List<DeliveryObserver> observers;

  /**
   * Constructor for Shop.
   *
   * @param name The name of the shop
   */
  public Shop(String name) {
    this.name = name;
    this.observers = new ArrayList<>();
  }

  /**
   * Creates and broadcasts a new delivery request to all registered drivers.
   *
   * @param deliveryAddress The delivery destination address
   * @param productDescription Description of the product to be delivered
   * @param price The price of the delivery
   */
  public void createDeliveryRequest(String deliveryAddress,
                                    String productDescription,
                                    double price) {
    DeliveryRequest request = new DeliveryRequest(this.name,
                                                  deliveryAddress,
                                                  productDescription,
                                                  price);
    notifyObservers(request);
  }

  /**
   * Register a new observer to receive notifications.
   *
   * @param observer The observer to register
   */
  @Override
  public void registerObserver(DeliveryObserver observer) {
    if (!observers.contains(observer)) {
      observers.add(observer);
    }
  }

  /**
   * Remove an observer from the notification list.
   *
   * @param observer The observer to remove
   */
  @Override
  public void removeObserver(DeliveryObserver observer) {
    observers.remove(observer);
  }

  /**
   * Notify all registered observers about a new delivery request.
   *
   * @param request The delivery request to notify about
   */
  @Override
  public void notifyObservers(DeliveryRequest request) {
    for (DeliveryObserver observer : observers) {
      observer.update(request);
    }
  }

  /**
   * Gets the name of the shop.
   *
   * @return The name of the shop
   */
  public String getName() {
    return name;
  }
}