package com.solera.lastprojectspingbootcamp2025.Repository;
import org.springframework.stereotype.Repository;
import com.solera.lastprojectspingbootcamp2025.Model.Vehicle;

import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long>{
}

