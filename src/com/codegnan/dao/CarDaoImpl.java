package com.codegnan.dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.exceptions.CarNotFoundException;
import com.codegnan.factory.ConnectionFactory;
import com.codegnan.model.Car;

public class CarDaoImpl implements CarDao{

	
	@Override
	public void save(Car car) {
		String sql="Insert Into cars(id, brand, model, price) values(?, ?, ?, ?)";
		try(Connection con=ConnectionFactory.getConnection();
				PreparedStatement ps=con.prepareStatement(sql)){
			
			ps.setInt(1,car.getId());
			ps.setString(2, car.getBrand());
			ps.setString(3, car.getModel());
			ps.setDouble(4, car.getPrice());
			int rowsAfffected=ps.executeUpdate();
			if(rowsAfffected == 1) {
				System.out.println("Records Inserted Successfully");
			} else {
				System.out.println("Record Insertion Failure");
			}
		} catch(SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public List<Car> findAll() {
		List<Car>cars=new ArrayList<>();
		String sql="select * from cars";
		try (Connection con=ConnectionFactory.getConnection();
				PreparedStatement ps=con.prepareStatement(sql);
				ResultSet rs=ps.executeQuery()) {
			while(rs.next()) {
				cars.add(new Car(
						rs.getInt("id"),
						rs.getString("Brand"),
						rs.getString("model"),
						rs.getDouble("price")
						));
			}
		} catch(SQLException e) {
			e.printStackTrace();
		}
		return cars;
	}

	@Override
	public Car findById(int id) throws CarNotFoundException {
		String sql="select * from cars where id = ?";
		try(Connection con=ConnectionFactory.getConnection();
				PreparedStatement ps=con.prepareStatement(sql)){
			
			ps.setInt(1,id);
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				return new Car(
						rs.getInt(1),
						rs.getString(2),
						rs.getString(3),
						rs.getDouble(4));
			} else {
				throw new CarNotFoundException("Car with Id : "+id+"Not Found");
			}
		} catch(SQLException e) {
			throw new CarNotFoundException("Database Error :" + e.getMessage());
		}
	}

	@Override
	public void update(Car car) throws CarNotFoundException {
		String sql="update cars set brand=?,model=?,price=? Where id=?";
		try(Connection con=ConnectionFactory.getConnection();
				PreparedStatement ps=con.prepareStatement(sql)){
			
			ps.setString(1,car.getBrand());
			ps.setString(2,car.getModel());
			ps.setDouble(3,car.getPrice());
			ps.setInt(4,car.getId());
			int rowsAffected=ps.executeUpdate();
			if(rowsAffected==0) {
				throw new CarNotFoundException("Car with Id : "+car.getId()+"Not found");
			} else {
				System.out.println("Updated : "+car);
			}
		} catch(SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteById(int id) throws CarNotFoundException {
		String sql="Delete from cars Where id=?";
		try(Connection con=ConnectionFactory.getConnection();
				PreparedStatement ps=con.prepareStatement(sql)){
			
			ps.setInt(1, id);
			int rowsAffected=ps.executeUpdate();
			if(rowsAffected==0) {
				throw new CarNotFoundException("Car with Id : " +id+"NotFound");
			} else {
				System.out.println("Deleted Id : "+id);
			}
		} catch(SQLException e) {
			e.printStackTrace();
		}
		
	}

}
