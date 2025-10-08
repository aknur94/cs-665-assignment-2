/**
 * Name: Aknur Shauyenov Course: CS-665 Software Designs & Patterns Date: 10/07/2025 File Name:
 * ConcreteDeliveryRequest.java Description: Implementation of DeliveryRequest class.
 */

package edu.bu.met.cs665.assignment2.deliveryrequest;

public class ConcreteDeliveryRequest implements DeliveryRequest {

  private String address;
  private String title;
  private String description;

  /**
   * Constructor for ConcreteDeliveryRequest class.
   * @param address address of delivery.
   * @param title title of delivery.
   * @param description description of delivery.
   */
  public ConcreteDeliveryRequest(String address, String title, String description) {
    this.address = address;
    this.title = title;
    this.description = description;
  }

  /**
   * Method for getting address of delivery.
   * @return address of delivery.
   */
  @Override
  public String getAddress() {
    return address;
  }

  /**
   * Method for getting title of delivery.
   * @return title of delivery.
   */
  @Override
  public String getTitle() {
    return title;
  }

  /**
   * Method for getting description of delivery.
   * @return description of delivery
   */
  @Override
  public String getDescription() {
    return description;
  }

  /**
   * Method for setting address of delivery.
   * @param address address of delivery.
   */
  public void setAddress(String address) {
    this.address = address;
  }

  /**
   * Method for setting title of delivery.
   * @param title title of delivery.
   */
  public void setTitle(String title) {
    this.title = title;
  }

  /**
   * Method for setting description of delivery.
   * @param description description of delivery.
   */
  public void setDescription(String description) {
    this.description = description;
  }
}
