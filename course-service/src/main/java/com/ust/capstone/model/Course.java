package com.ust.capstone.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "courses")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotBlank
    @Column(nullable = false, unique = true, length = 20)
    private String code;

    @NotBlank
    @Column(nullable = false, length = 100)
    private String title;

    @NotBlank
    @Column(nullable = false, length = 40)
    private String category;

    /** Course fee in whole cents. Long, never double, so money is exact. */
    @Min(0)
    @Column(name = "fee_cents", nullable = false)
    private long feeCents;

    /** Seats available in total. */
    @Min(1)
    @Column(nullable = false)
    private int seats;

    /** Seats already taken. */
    @Min(0)
    @Column(nullable = false)
    private int enrolled;

    /** False when the course is not offered at present. */
    @Column(nullable = false)
    private boolean active;
}
