package com.solera.lastprojectspingbootcamp2025.Controllers;

import com.solera.lastprojectspingbootcamp2025.Model.Vehicle;
import com.solera.lastprojectspingbootcamp2025.Model.VehicleDTO;
import com.solera.lastprojectspingbootcamp2025.Services.VehicleService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
    
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

	public VehicleController(VehicleService vehicleService) {
		this.vehicleService = vehicleService;
	}

	@GetMapping
	public List<VehicleDTO> getAllVehicles() {
		return vehicleService.getAllVehicles().stream()
			.map(this::toDTO)
			.collect(Collectors.toList());
	}

	@GetMapping("/{id}")
	public ResponseEntity<VehicleDTO> getVehicleById(@PathVariable Long id) {
		return vehicleService.getVehicleById(id)
				.map(vehicle -> ResponseEntity.ok(toDTO(vehicle)))
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public Vehicle createVehicle(@Valid @RequestBody Vehicle vehicle) {
		return vehicleService.createVehicle(vehicle);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Vehicle> updateVehicle(@PathVariable Long id, @Valid @RequestBody Vehicle vehicle) {
		Vehicle updated = vehicleService.updateVehicle(id, vehicle);
		return ResponseEntity.ok(updated);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteVehicle(@PathVariable Long id) {
		vehicleService.deleteVehicle(id);
		return ResponseEntity.noContent().build();
	}

	private VehicleDTO toDTO(Vehicle vehicle) {
		return new VehicleDTO(
			vehicle.getId(),
			vehicle.getVin(),
			vehicle.getMake(),
			vehicle.getModel(),
			vehicle.getModelYear(),
			vehicle.getLocation(),
			vehicle.getStatus()
		);
	}
}
