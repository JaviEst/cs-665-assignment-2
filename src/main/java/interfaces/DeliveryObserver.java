/*
 * Name: Javier Esteban de Celis
 * Date: 10/05/2025
 * File Name: DeliveryObserver.java
 * Description: This file defines the observer interface for the delivery notification system.
 * Assignment #: 2
 * Course CS665
 */

package interfaces;

import delivery.DeliveryRequest;

/**
 * Observer interface for the delivery notification system.
 * Defines the method that will be called when a delivery request is available.
 */
public interface DeliveryObserver {
  /**
   * Update method called when a delivery request is available.
   *
   * @param request The delivery request details
   */
  void update(DeliveryRequest request);
}