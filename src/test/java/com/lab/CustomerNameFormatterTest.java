package com.lab;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CustomerNameFormatterTest {
  @Test
  void formatsCustomerName() {
    assertEquals("Lan NGUYEN", new CustomerNameFormatter().format(" Lan ", "nguyen"));
  }
}
