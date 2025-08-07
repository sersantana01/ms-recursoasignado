package com.promad.recursoasignado.dto;

public class NotificacionEstatusUnidadSiga {
	
	private NotificacionBeanSiga vehicle;
	
	
	
	public NotificacionEstatusUnidadSiga( String idBusinessUnit, String idVehicle, String plate, String pICKUP,
			String vehicleType, String status) {
		
	 
		NotificacionBeanSiga beanSiga =new 
				NotificacionBeanSiga(idBusinessUnit, idVehicle, plate, pICKUP, vehicleType, status);
		
		setVehicle(beanSiga);
		
	}
	public  NotificacionEstatusUnidadSiga() {
		
		
	}

	public NotificacionBeanSiga getVehicle() {
		return vehicle;
	}

	public void setVehicle(NotificacionBeanSiga vehicle) {
		this.vehicle = vehicle;
	}

	
}
