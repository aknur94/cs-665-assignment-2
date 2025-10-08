/**
 * Name: Aknur Shauyenov Course: CS-665 Software Designs & Patterns Date: 10/07/2025 File Name:
 * TestShop.java Description: This is test class for testing Shop publishing DeliveryRequest to
 * Drivers
 */
package edu.bu.met.cs665;

import edu.bu.met.cs665.assignment2.deliveryrequest.ConcreteDeliveryRequest;
import edu.bu.met.cs665.assignment2.deliveryrequest.DeliveryRequest;
import edu.bu.met.cs665.assignment2.driver.ConcreteDriver;
import edu.bu.met.cs665.assignment2.driver.Driver;
import edu.bu.met.cs665.assignment2.shop.ConcreteShop;
import edu.bu.met.cs665.assignment2.shop.Shop;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class TestShop {

  private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
  private final PrintStream originalOut = System.out;
  private final DeliveryRequest deliveryRequest = new ConcreteDeliveryRequest(
      "685 Comm Ave", "Pizza", "Pizza for students"
  );

  /**
   * This method runs before each test method.
   * It sets up System.out.print stream to printStream, so that we can catch it.
   */
  @Before
  public void setUpStreams() {
    System.setOut(new PrintStream(outContent));
  }

  /**
   * This method runs after each method.
   * It sets up System.out.print stream to original, default System.out stream.
   */
  @After
  public void restoreStreams() {
    System.setOut(originalOut);
  }

  /**
   * Testing if drivers not activated then no one should receive message
   */
  @Test
  public void testNoOneReceivingIfThereIsNoListeners() {
    //Given: shop with one not activated driver
    Shop shop = new ConcreteShop();
    Driver driver = new ConcreteDriver("John", shop);

    //when: notify empty drivers with requests
    shop.notifyDrivers(deliveryRequest);

    //then: sout should print only message about notifying drivers, but no driver is receiving it
    String outContentString = outContent.toString();
    assert outContentString.contains("Notifying Drivers. Title: Pizza\n")
        && !outContentString.contains("John received Delivery Request");
  }


  /**
   * Testing if some drivers activated and some drivers are not. Only activated drivers should
   * receive message.
   */
  @Test
  public void testSomeActivatedDriversReceiveMessage() {
    //Given: shop with some activated drivers and some not activated yet drivers
    Shop shop = new ConcreteShop();
    Driver driver1 = new ConcreteDriver("John", shop);
    Driver driver2 = new ConcreteDriver("Jane", shop);
    Driver driver3 = new ConcreteDriver("Drake", shop);
    driver1.activate();
    driver2.activate();

    //when: notify activated(driver1, driver2) drivers
    shop.notifyDrivers(deliveryRequest);

    //then: sout should print message about notifying drivers, driver1 and driver2 should receive them
    String outContentString = outContent.toString();
    assert outContentString.contains("Notifying Drivers. Title: Pizza\n")
        && !outContentString.contains("Drake received Delivery Request")
        && outContentString.contains("John received Delivery Request")
        && outContentString.contains("Jane received Delivery Request");
  }

  /**
   * Test if all drivers are active, then all should receive message
   */
  @Test
  public void testAllDriversActive() {
    //Given: shop with activated drivers
    Shop shop = new ConcreteShop();
    Driver driver1 = new ConcreteDriver("John", shop);
    Driver driver2 = new ConcreteDriver("Jane", shop);
    Driver driver3 = new ConcreteDriver("Drake", shop);
    driver1.activate();
    driver2.activate();
    driver3.activate();

    //when: notify all drivers
    shop.notifyDrivers(deliveryRequest);

    //then: sout should print message about notifying drivers, all drivers should receive them
    String outContentString = outContent.toString();
    assert outContentString.contains("Notifying Drivers. Title: Pizza\n")
        && outContentString.contains("Drake received Delivery Request")
        && outContentString.contains("John received Delivery Request")
        && outContentString.contains("Jane received Delivery Request");
  }

  /**
   * Test deactivation of driver, deactivated driver shouldn't receive message.
   */
  @Test
  public void testDeactivateDriver() {
    //Given: shop with activated drivers and one is deactivating after activate
    Shop shop = new ConcreteShop();
    Driver driver1 = new ConcreteDriver("John", shop);
    Driver driver2 = new ConcreteDriver("Jane", shop);
    Driver driver3 = new ConcreteDriver("Drake", shop);
    driver1.activate();
    driver2.activate();
    driver3.activate();
    driver3.deactivate();

    //when: notify all active drivers, driver3 is not active
    shop.notifyDrivers(deliveryRequest);

    //then: sout should print message about notifying drivers, all drivers should receive them, except driver3
    String outContentString = outContent.toString();
    assert outContentString.contains("Notifying Drivers. Title: Pizza\n")
        && !outContentString.contains("Drake received Delivery Request")
        && outContentString.contains("John received Delivery Request")
        && outContentString.contains("Jane received Delivery Request");
  }
}
