package de.itsm.beleg.model;

public class ServiceNowIncident {

  private String number;
  private String short_description;
  private String description;
  private String state;
  private String opened_at;

  public ServiceNowIncident() {}

  public String getNumber() {
    return number;
  }

  public void setNumber(String number) {
    this.number = number;
  }

  public String getShortDescription() {
    return short_description;
  }

  public void setShortDescription(String short_description) {
    this.short_description = short_description;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public String getState() {
    return state;
  }

  public void setState(String state) {
    this.state = state;
  }

  public String getOpened_at() {
    return opened_at;
  }

  public void setOpened_at(String opened_at) {
    this.opened_at = opened_at;
  }
}

