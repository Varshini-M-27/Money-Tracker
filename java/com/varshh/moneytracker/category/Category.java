package com.varshh.moneytracker.category;

import jakarta.persistence.*;

@Entity
@Table(name = "categories")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 10)
    private String type;

    protected Category() {
    }
    public Long getId() {
    return id;
}

public String getName() {
    return name;
}

public String getType() {
    return type;
}
}