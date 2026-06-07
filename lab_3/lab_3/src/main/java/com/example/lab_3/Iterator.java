package com.example.lab_3;

public interface Iterator {
    boolean hasNext();
    Object next();
    Object preview();
    boolean hasPreview();
    Object first();
    Object last();
    int currentIndex();
    int totalCount();
}
