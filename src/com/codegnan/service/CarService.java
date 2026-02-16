package com.codegnan.service;

import java.util.List;

import com.codegnan.exceptions.CarNotFoundException;
import com.codegnan.model.Car;

public interface CarService {
	public void addCar(Car car);
	public List<Car>getAllCars();
	public Car getCarById(int id) throws CarNotFoundException;
	public void updateCar(Car car) throws CarNotFoundException;
	public void deleteCar(int id) throws CarNotFoundException;
}
