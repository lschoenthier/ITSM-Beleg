package de.itsm.beleg.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ServiceNowIncident {

  private String number;
  @JsonProperty("short_description")
  private String shortDescription;
  private String description;
  private String state;
  @JsonProperty("opened_at")
  private String openedAt;

  public ServiceNowIncident() {}

  public String getNumber() {
    return number;
  }

  public void setNumber(String number) {
    this.number = number;
  }

  public String getShortDescription() {
    return shortDescription;
  }

  public void setShortDescription(String short_description) {
    this.shortDescription = short_description;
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
    return openedAt;
  }

  public void setOpenedAt(String opened_at) {
    this.openedAt = opened_at;
  }
}

