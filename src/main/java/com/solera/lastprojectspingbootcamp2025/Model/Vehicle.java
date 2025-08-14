package com.solera.lastprojectspingbootcamp2025.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "Vehicle")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vehicle_id")
    private Long id;

    @Pattern(regexp = "^[a-zA-Z0-9 ]+$", message = "Make must contain only letters, numbers, and spaces")
    @NotBlank(message = "Make is required")
    @Size(max = 200, message = "Make must have a maximum of 200 characters")
    @Column(name = "make")
    private String make;

    @Pattern(regexp = "^[a-zA-Z0-9 ]+$", message = "Model name must contain only letters, numbers, and spaces")
    @NotBlank(message = "Model name is required")
    @Size(max = 200, message = "Model name must have a maximum of 200 characters")
    @Column(name = "model")
    private String model;

    @Pattern(regexp = "^[0-9]+$", message = "Year must contain only numbers")
    @NotBlank(message = "Year is required")
    @Pattern(regexp = "^[0-9]+$", message = "Year must contain only numbers")
    @Size(min = 4, max = 4, message = "Year must be exactly 4 characters")
    @Column(name = "modelYear")
    private String modelYear;

    @NotBlank(message = "VIN cannot be empty")
    @Pattern(regexp = "^[a-zA-Z0-9]+$", message = "VIN must contain only letters and numbers")
    @Size(min = 17, max = 17, message = "VIN must be exactly 17 characters")
    @Column(name = "vin", nullable = false, length = 17, unique = true)
    private String vin;

    @Pattern(regexp = "^[a-zA-Z0-9 ]+$", message = "Location must contain only letters, numbers, and spaces")
    @NotBlank(message = "Location is required")
    @Size(max = 200, message = "Location must have a maximum of 200 characters")
    @Column(name = "location")
    private String location;

    @Column(name = "status", nullable = false)
    private Boolean status;
}
