/*
 * Name: Javier Esteban de Celis
 * Date: 10/05/2025
 * File Name: DeliverySubject.java
 * Description: This file defines the subject interface for the delivery notification system.
 * Assignment #: 2
 * Course CS665
 */

package interfaces;

import delivery.DeliveryRequest;

/**
 * Subject interface for the delivery notification system.
 * Defines methods to manage observers and notify them of updates.
 */
public interface DeliverySubject {
  /**
   * Register a new observer to receive notifications.
   *
   * @param observer The observer to register
   */
  void registerObserver(DeliveryObserver observer);

  /**
   * Remove an observer from the notification list.
   *
   * @param observer The observer to remove
   */
  void removeObserver(DeliveryObserver observer);

  /**
   * Notify all registered observers about a new delivery request.
   *
   * @param request The delivery request to notify about
   */
  void notifyObservers(DeliveryRequest request);
}