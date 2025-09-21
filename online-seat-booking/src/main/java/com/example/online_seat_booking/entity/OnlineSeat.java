package com.example.online_seat_booking.entity;

import jakarta.persistence.*;

@Entity
public class OnlineSeat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "seat_row")   // renamed to avoid reserved keyword
    private int row;

    @Column(name = "seat_col")   // safer column name
    private int col;


    private String bookedBy;

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public void setCol(int col) {
        this.col = col;
    }

    public void setBookedBy(String bookedBy) {
        this.bookedBy = bookedBy;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public String getBookedBy() {
        return bookedBy;
    }
}