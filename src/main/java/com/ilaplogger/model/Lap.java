package com.ilaplogger.model;


import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "lap")
public class Lap {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int lapTimeMs;

    private int lapCount;

    @ManyToOne
    @JoinColumn(name = "session_id")
    private Session session;
}
