package com.codegnan.service;

import java.util.List;

import com.codegnan.dao.CarDao;
import com.codegnan.dao.CarDaoImpl;
import com.codegnan.exceptions.CarNotFoundException;
import com.codegnan.model.Car;

public class CarServiceImpl implements CarService{
	
	private CarDao dao=new CarDaoImpl();

	@Override
	public void addCar(Car car) {
		dao.save(car);
		
	}

	@Override
	public List<Car>getAllCars() {
		return dao.findAll();
	}

	@Override
	public Car getCarById(int id) throws CarNotFoundException {
		return dao.findById(id);
	}

	@Override
	public void updateCar(Car car) throws CarNotFoundException {
		dao.update(car);
	}

	@Override
	public void deleteCar(int id) throws CarNotFoundException {
		dao.deleteById(id);
		
	}

}
