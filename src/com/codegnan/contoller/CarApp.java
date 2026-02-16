package com.codegnan.contoller;

import java.util.List;

import com.codegnan.exceptions.CarNotFoundException;
import com.codegnan.model.Car;
import com.codegnan.service.CarService;
import com.codegnan.service.CarServiceImpl;

public class CarApp {
	public static void main(String[] args) {
		
		CarService service=new CarServiceImpl();
		
		// Add Cars
//		service.addCar(new Car(01,"Honda","City",1200000));
//		service.addCar(new Car(02,"Toyota","Fortuner",4200000));
//		service.addCar(new Car(03,"Tata","Zest",8000000));
//		service.addCar(new Car(04,"MG","Hector",2400000));
//		service.addCar(new Car(05,"Hyundai","Creata",8000000));
//		System.out.println("Cars Added Successfully");
		
		// Show all Cars
//		System.out.println("ID\tBrand\tModel\tSalary");
//		System.out.println("---------------");
//		List<Car>cars=service.getAllCars();
//		for(Car car:cars){
//		System.out.println(car);
		
		// Get Car by ID 03
//		try {
//			Car car1=service.getCarById(03);
//			System.out.println(" Car Found : "+car1);
//		} catch(CarNotFoundException e) {
//			e.printStackTrace();
//		}
		
		// Update Car Id 04
//		try {
//			service.updateCar(
//					new Car(04,"Mahindra","Thar",3000000));
//		}catch(CarNotFoundException e) {
//			e.printStackTrace();		
//		}
		
	    // Delete Vehicle ID 05
//		try {
//			service.deleteCar(05);
//			System.out.println("Car Deleted Successfully");
//		} catch(CarNotFoundException e) {
//			e.printStackTrace();
//		}
		
	     //Final Car List
		System.out.println("\nAfter all Modifications, Vehicle List:");
		System.out.println("-----------------------");
		service.getAllCars().forEach(System.out::println);
	}
}
