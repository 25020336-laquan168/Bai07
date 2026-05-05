package com.lab;

import java.util.ArrayList;

public final class CustomerNameFormatter {
  public String format(String firstName, String lastName) {
    if (firstName == null || firstName.isBlank()) {
      throw new IllegalArgumentException("First name is required");
    }
    if (lastName == null || lastName.isBlank()) {
      throw new IllegalArgumentException("Last name is required");
    }
    return firstName.trim() + " " + lastName.trim().toUpperCase();
  }
}
