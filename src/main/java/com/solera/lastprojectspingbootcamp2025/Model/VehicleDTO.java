package com.solera.lastprojectspingbootcamp2025.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VehicleDTO {
    private Long id;
    private String vin;
    private String make;
    private String model;
    private String modelYear;
    private String location;
    private Boolean status;
}
