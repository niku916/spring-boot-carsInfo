package com.carsInfo.DTO.request;

import java.util.List;

public class ResqustDto {
	
	private String brandName;
	private List<CarInfo> cardetails;
	
	
	public String getBrandName() {
		return brandName;
	}
	public void setBrandName(String brandName) {
		this.brandName = brandName;
	}
	public List<CarInfo> getCardetails() {
		return cardetails;
	}
	public void setCardetails(List<CarInfo> cardetails) {
		this.cardetails = cardetails;
	}
	
	

}
