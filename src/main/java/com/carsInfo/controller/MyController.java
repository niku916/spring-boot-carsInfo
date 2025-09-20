package com.carsInfo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.carsInfo.DTO.request.ResqustDto;
import com.carsInfo.DTO.response.ResponseDto;

@RestController
public class MyController {

	@GetMapping("/hello")
	public String sayHello() {

		return "Say Hello";
	}

	@PostMapping("/listOfCarInfo")
	public ResponseDto getCarInfo(@RequestBody ResqustDto dto) {
		ResponseDto responseDto = new ResponseDto();
		responseDto.setBrandName(dto.getBrandName());
		responseDto.setCardetails(dto.getCardetails());
		responseDto.setMessage("all Car details featcged successfully");

		return responseDto;

	}

}
