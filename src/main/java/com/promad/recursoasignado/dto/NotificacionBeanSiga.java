package com.promad.recursoasignado.dto;

public class NotificacionBeanSiga {

	
	private String IdBusinessUnit;
	private String IdVehicle;
	private String Plate;
	private String Brand;
	private String VehicleType;
	private String Status;
	
	private UserVehiculoTokenSiga Client;
	
	
	public NotificacionBeanSiga(String idBusinessUnit, String idVehicle, String plate, String Brand,
			String vehicleType, String status) {
		super();
		IdBusinessUnit = idBusinessUnit;
		IdVehicle = idVehicle;
		Plate = plate;
		this.Brand = Brand;
		VehicleType = vehicleType;
		Status = status;
		
		Client=new UserVehiculoTokenSiga();
	
	
	}
	
	
	public UserVehiculoTokenSiga getClient() {
		return Client;
	}
	public void setClient(UserVehiculoTokenSiga client) {
		Client = client;
	}
	public String getIdBusinessUnit() {
		return IdBusinessUnit;
	}
	public void setIdBusinessUnit(String idBusinessUnit) {
		IdBusinessUnit = idBusinessUnit;
	}
	public String getIdVehicle() {
		return IdVehicle;
	}
	public void setIdVehicle(String idVehicle) {
		IdVehicle = idVehicle;
	}
	public String getPlate() {
		return Plate;
	}
	public void setPlate(String plate) {
		Plate = plate;
	}
	
	public String getBrand() {
		return Brand;
	}


	public void setBrand(String brand) {
		Brand = brand;
	}


	public String getVehicleType() {
		return VehicleType;
	}
	public void setVehicleType(String vehicleType) {
		VehicleType = vehicleType;
	}
	public String getStatus() {
		return Status;
	}
	public void setStatus(String status) {
		Status = status;
	}
	
	
}
