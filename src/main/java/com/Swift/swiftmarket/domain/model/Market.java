package com.Swift.swiftmarket.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table (name = "tb_market")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Market {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name_fantasy", nullable = false, length = 100)
    private String nameFantasy;

    @Column(unique = true, nullable = false, length = 14)
    private String cnpj;

    private String address;
    private String telephone;

    private boolean active = true;
}
