package com.elie.attieh.library.dtos.patron;

import jakarta.validation.constraints.Size;

public class PatronUpdateDTO {
  @Size(min = 2, max = 100, message = "name must be between 2 and 100 characters")
  private String name;

  @Size(min = 5, max = 255, message = "contactInfo must be between 5 and 255 characters")
  private String contactInfo;

  public PatronUpdateDTO() {
  }

  public PatronUpdateDTO(String name, String contactInfo) {
    this.name = name;
    this.contactInfo = contactInfo;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getContactInfo() {
    return contactInfo;
  }

  public void setContactInfo(String contactInfo) {
    this.contactInfo = contactInfo;
  }
}
