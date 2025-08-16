package com.Manoj.Assignment1.dto;

import lombok.Data;

@Data
public class BookRequest {
    private String title;
    private String author;
    private String genre;
    private int availableCopies;

}
