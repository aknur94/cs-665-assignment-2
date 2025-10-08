/**
 * Name: Aknur Shauyenov Course: CS-665 Software Designs & Patterns Date: 10/07/2025 File Name:
 * DeliveryRequest.java Description: Interface class for DeliveryRequest object, it is a message
 * between Shop and Driver.
 */

package edu.bu.met.cs665.assignment2.deliveryrequest;

public interface DeliveryRequest {

  /**
   * Method for getting address of delivery.
   * @return address of delivery.
   */
  String getAddress();

  /**
   * Method for getting title of delivery.
   * @return title of delivery.
   */
  String getTitle();

  /**
   * Method for getting description of delivery.
   * @return description of delivery.
   */
  String getDescription();
}
