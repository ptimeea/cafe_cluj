package com.timeea.CafeCluj.cafe;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "cafes")

public class Cafe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String address;
    private double latitude;
    private double longitude;
    private boolean hasWifi;
    private boolean hasSockets;
    private int quietness;
    @Column(nullable = false, precision = 6, scale = 2)
    private BigDecimal lattePrice;
    @Column(nullable = false, length = 1000)
    private String description;

    protected Cafe() {}

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public boolean getHasWifi() {
        return hasWifi;
    }

    public boolean getHasSockets() {
        return hasSockets;
    }

    public int getQuietness() {
        return quietness;
    }

    public BigDecimal getLattePrice() {
        return lattePrice;
    }

    public String getDescription() {
        return description;
    }
}
