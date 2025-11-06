// src/main/java/com/example/crudapp/Book.java
package com.example.crudapp;

import lombok.Data;

@Data
public class Book {
    private Long id;
    private String title;
    private String author;
}