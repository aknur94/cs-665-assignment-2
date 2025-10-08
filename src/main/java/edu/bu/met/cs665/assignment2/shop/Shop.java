/**
 * Name: Aknur Shauyenov Course: CS-665 Software Designs & Patterns Date: 10/07/2025 File Name:
 * Shop.java Description: Interface class for Shop object, it is publisher.
 */

package edu.bu.met.cs665.assignment2.shop;

import edu.bu.met.cs665.assignment2.deliveryrequest.DeliveryRequest;
import edu.bu.met.cs665.assignment2.driver.Driver;

public interface Shop {

  /**
   * Notify every driver who is subscribed with DeliveryRequest.
   * @param deliveryRequest data about delivery such as address, title, description
   */
  void notifyDrivers(DeliveryRequest deliveryRequest);

  /**
   * Subscribing Driver to publisher(Shop).
   * @param driver subscriber.
   */
  void joinLine(Driver driver);

  /**
   * Unsubscribing Driver from publisher(Shop).
   * @param driver subscriber to be unsubscribed.
   */
  void leaveLine(Driver driver);
}
