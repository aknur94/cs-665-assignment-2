/**
 * Name: Aknur Shauyenov Course: CS-665 Software Designs & Patterns Date: 10/07/2025 File Name:
 * ConcreteDriver.java Description: Implementation of Driver interface.
 */

package edu.bu.met.cs665.assignment2.driver;

import edu.bu.met.cs665.assignment2.deliveryrequest.DeliveryRequest;
import edu.bu.met.cs665.assignment2.shop.Shop;

public class ConcreteDriver implements Driver {

  private final String name;
  private final Shop shop;

  /**
   * Constructor for ConcreteDriver.
   * @param name name of driver.
   * @param shop shop to which driver attached, publisher of messages.
   */
  public ConcreteDriver(String name, Shop shop) {
    this.name = name;
    this.shop = shop;
  }

  /**
   * Method in which driver receives message about new DeliveryRequest.
   * @param deliveryRequest data about delivery such as address, title, description.
   */
  @Override
  public void receiveDeliveryRequest(DeliveryRequest deliveryRequest) {
    System.out.printf("Driver %s received Delivery Request: Title:%s\n",
        name, deliveryRequest.getTitle());
  }

  /**
   * Method for activating driver.
   */
  @Override
  public void activate() {
    System.out.printf("Driver %s is activated\n", name);
    shop.joinLine(this);
  }

  /**
   * Method for deactivating driver.
   */
  @Override
  public void deactivate() {
    System.out.println("Driver " + name + " is deactivated");
    shop.leaveLine(this);
  }
}
