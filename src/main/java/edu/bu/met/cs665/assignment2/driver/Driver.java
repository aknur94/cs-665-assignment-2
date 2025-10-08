/**
 * Name: Aknur Shauyenov Course: CS-665 Software Designs & Patterns Date: 10/07/2025 File Name:
 * Driver.java Description: Interface class for Driver object, it is subscriber.
 */

package edu.bu.met.cs665.assignment2.driver;

import edu.bu.met.cs665.assignment2.deliveryrequest.DeliveryRequest;

public interface Driver {

  /**
   * Function when subscriber gets new message.
   * @param deliveryRequest data about delivery such as address, title, description.
   */
  void receiveDeliveryRequest(DeliveryRequest deliveryRequest);

  /**
   * Function to activate driver.
   */
  void activate();

  /**
   * Function to deactivate driver.
   */
  void deactivate();
}
