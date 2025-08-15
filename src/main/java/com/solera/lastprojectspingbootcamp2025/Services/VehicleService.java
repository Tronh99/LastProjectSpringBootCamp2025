package com.solera.lastprojectspingbootcamp2025.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.solera.lastprojectspingbootcamp2025.Model.Vehicle;
import com.solera.lastprojectspingbootcamp2025.Repository.VehicleRepository;

@Service
public class VehicleService {
    @Autowired
	private VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
		this.vehicleRepository = vehicleRepository;
	}

	public java.util.List<Vehicle> getAllVehicles() {
		return vehicleRepository.findAll();
	}

	public java.util.Optional<Vehicle> getVehicleById(Long id) {
		return vehicleRepository.findById(id);
	}

	public Vehicle createVehicle(Vehicle vehicle) {
		try {
			return vehicleRepository.save(vehicle);
		} catch (DataIntegrityViolationException ex) {
			if (ex.getMessage() != null && ex.getMessage().toLowerCase().contains("vin")) {
				throw new DuplicateVinException(vehicle.getVin());
			}
			throw ex;
		}
	}

	public Vehicle updateVehicle(Long id, Vehicle vehicleDetails) {
		return vehicleRepository.findById(id).map(vehicle -> {
			vehicle.setMake(vehicleDetails.getMake());
			vehicle.setModel(vehicleDetails.getModel());
			vehicle.setModelYear(vehicleDetails.getModelYear());
			vehicle.setVin(vehicleDetails.getVin());
			vehicle.setLocation(vehicleDetails.getLocation());
			vehicle.setStatus(vehicleDetails.getStatus());
			
			try {
				return vehicleRepository.save(vehicle);
			} catch (DataIntegrityViolationException ex) {
				if (ex.getMessage() != null && ex.getMessage().toLowerCase().contains("vin")) {
					throw new DuplicateVinException(vehicleDetails.getVin());
				}
				throw ex;
			}
		}).orElseThrow(() -> new RuntimeException("Vehicle not found with id " + id));
	}

	public void deleteVehicle(Long id) {
		vehicleRepository.deleteById(id);
	}
}
