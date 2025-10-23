package com.ebootis.spring_boot.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@Entity
public class Article {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String description;
    private String form;
    private Integer price;

    @OneToMany(mappedBy = "article")
    private List<Stock> stocks;

    @OneToMany(mappedBy = "article")
    private List<Process> processes;
}
