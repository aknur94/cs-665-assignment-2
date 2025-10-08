/**
 * Name: Aknur Shauyenov Course: CS-665 Software Designs & Patterns Date: 10/07/2025 File Name:
 * ConcreteShop.java Description: Implementation of Shop.java interface.
 */

package edu.bu.met.cs665.assignment2.shop;

import edu.bu.met.cs665.assignment2.deliveryrequest.DeliveryRequest;
import edu.bu.met.cs665.assignment2.driver.Driver;
import java.util.ArrayList;
import java.util.List;

public class ConcreteShop implements Shop {

  private final List<Driver> drivers;

  /**
   * Constructor for ConcreteShop class.
   * Instantiating drivers as empty ArrayList.
   */
  public ConcreteShop() {
    this.drivers = new ArrayList<>();
  }

  /**
   * Sending message to subscribed drivers.
   * @param deliveryRequest data about delivery such as address, title, description.
   */
  @Override
  public void notifyDrivers(DeliveryRequest deliveryRequest) {
    System.out.printf("Notifying Drivers. Title: %s\n", deliveryRequest.getTitle());
    drivers.forEach(it -> it.receiveDeliveryRequest(deliveryRequest));
  }

  /**
   * Adding driver to list of drivers(subscribers).
   * @param driver subscriber.
   */
  @Override
  public void joinLine(Driver driver) {
    drivers.add(driver);
  }

  /**
   * Removing(unsubscribing) driver from drivers.
   * @param driver subscriber to be unsubscribed.
   */
  @Override
  public void leaveLine(Driver driver) {
    drivers.remove(driver);
  }
}
