package com.carsInfo.DTO.response;

import java.util.List;

import com.carsInfo.DTO.request.CarInfo;

public class ResponseDto {
	
	private String brandName;
	private List<CarInfo> cardetails;
	private String message;
	
	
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
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}

}
