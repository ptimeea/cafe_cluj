package com.timeea.CafeCluj.cafe;

import jakarta.persistence.*;

@Entity
@Table(name = "tags")

public class Tag {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String name;

    protected Tag(){}

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
