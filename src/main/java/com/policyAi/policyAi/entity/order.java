package com.policyAi.policyAi.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "orders")
public class order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

}
