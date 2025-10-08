/**
 * Name: Aknur Shauyenov Course: CS-665 Software Designs & Patterns Date: 10/07/2025 File Name:
 * Main.java Description: This is runnable class that shows every possible scenarios.
 */

package edu.bu.met.cs665.assignment2;

import edu.bu.met.cs665.assignment2.deliveryrequest.ConcreteDeliveryRequest;
import edu.bu.met.cs665.assignment2.driver.ConcreteDriver;
import edu.bu.met.cs665.assignment2.driver.Driver;
import edu.bu.met.cs665.assignment2.shop.ConcreteShop;
import edu.bu.met.cs665.assignment2.shop.Shop;

public class Main {

  /**
   * Runnable java class.
   * @param args arguments to pass to application.
   */
  public static void main(String[] args) {
    Shop shop = new ConcreteShop();
    final Driver driver1 = new ConcreteDriver("John", shop);
    final Driver driver2 = new ConcreteDriver("George", shop);
    final Driver driver3 = new ConcreteDriver("Drake", shop);
    final Driver driver4 = new ConcreteDriver("David", shop);
    final Driver driver5 = new ConcreteDriver("Edwin", shop);

    shop.notifyDrivers(new ConcreteDeliveryRequest("685 Comm Ave", "Pizza", "Pizza for students"));

    driver1.activate();

    shop.notifyDrivers(
        new ConcreteDeliveryRequest("21 Boylston St", "KFC", "One driver gets notification"));

    driver2.activate();
    driver3.activate();
    driver4.activate();
    driver5.activate();

    shop.notifyDrivers(
        new ConcreteDeliveryRequest("485 Buick St", "Burger King", "All drivers are notified"));

    driver1.deactivate();
    driver2.deactivate();

    shop.notifyDrivers(new ConcreteDeliveryRequest("23 Washington St", "Boston Halal",
        "dr1 and dr2 should not receive message, others do"));
  }
}
