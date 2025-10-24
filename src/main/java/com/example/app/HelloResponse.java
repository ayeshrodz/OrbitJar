// src/main/java/com/example/app/HelloResponse.java
package com.example.app;

public class HelloResponse {
  public String message;
  public String name;
  public long timestamp;

  public HelloResponse(String message, String name, long timestamp) {
    this.message = message; this.name = name; this.timestamp = timestamp;
  }
}