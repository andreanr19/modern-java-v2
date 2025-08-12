package com.modernjava.record;

import com.modernjava.records.Product;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ProductTest {

  @Test
    void createProduct(){
      var product = new Product("Iphone",
              new BigDecimal("999.99"),
              "ELECTRONICS");
      System.out.println("product: " + product);
      assertEquals("Iphone", product.name());
  }
  @Test
  void nameNotValid(){
    var exception = assertThrows(IllegalArgumentException.class,
            () -> new Product("",
                    new BigDecimal("999.99"),
                    "ELECTRONICS"));

    assertEquals("name is not valid!", exception.getMessage());
  }

  @Test
  void costNotValid(){
    var exception = assertThrows(IllegalArgumentException.class,
            () -> new Product("Iphone",
                    new BigDecimal("-999.99"),
                    "ELECTRONICS"));

    assertEquals("Cost is not valid!", exception.getMessage());
  }

  @Test
  void createProductCustomConstructor(){
    var product = new Product("Iphone",
            new BigDecimal("999.99"));
    System.out.println("product: " + product);
    assertEquals("Iphone", product.name());
    assertEquals("GENERAL", product.type());
  }

  @Test
  void createProductComparison(){
    var product = new Product("Iphone",
            new BigDecimal("999.99"), "ELECTRONICS1");
    var product1 = new Product("Iphone",
            new BigDecimal("999.99"), "ELECTRONICS");

    assertEquals(product, product1);
  }
}