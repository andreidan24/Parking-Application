package ro.parking.repository;

import java.util.List;

import Util.DAOException;
import ro.parking.datastructures.Car;

public interface CarRepositoryInterface {

	public List<Car> listCars();
	
	public int insertCar(Car car);
	
	public void deleteCar(int carId) throws DAOException;
	
	public void updateCar(Car car) throws DAOException;
	
	public Car findCarById(int carId);
	
	public Car findCarByLot(int carId, int lotId);
	
}
