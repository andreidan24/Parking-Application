package ro.parking.business;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import Util.BOException;
import Util.DAOException;
import ro.parking.datastructures.Car;
import ro.parking.datastructures.Lot;
import ro.parking.datastructures.User;
import ro.parking.repository.CarRepository;
import ro.parking.repository.LotRepository;

@Service
public class CarBO {

	@Autowired
	private CarRepository carRepository;

	public CarRepository getCarRepository() {
		return carRepository;
	}

	public void setCarRepository(CarRepository carRepository) {
		this.carRepository = carRepository;
	}

	@Transactional
	public void insertCar(int userId, String model, String brand, String color, int lotId) throws DAOException {
		Car car = new Car();

		User user = new User();
		Lot lot = new Lot();

		user.setId(userId);
		lot.setLot_id(lotId);
		car.setUser(user);
		car.setLot(lot);
		car.setBrand(brand);
		car.setColor(color);
		car.setModel(model);

		carRepository.insertCar(car);
	}

	@Transactional
	public void deleteCar(int carId) throws BOException {
		try {
			carRepository.deleteCar(carId);
		} catch (DAOException e) {
			e.printStackTrace();
		}
	}

	@Transactional
	public void updateCar(int userId, String model, String brand, String color, int lotId) throws DAOException {
		Car car = new Car();
		User user = new User();
		Lot lot = new Lot();

		user.setId(userId);
		lot.setLot_id(lotId);
		lot.setAvailable(false);
		car.setUser(user);
		car.setLot(lot);
		car.setBrand(brand);
		car.setColor(color);
		car.setModel(model);
		carRepository.updateCar(car);
	}

	@Transactional
	public List<Car> listAllCars() {
		return carRepository.listCars();
	}

	@Transactional
	public Car getCarById(int carId) {
		return carRepository.findCarById(carId);
	}

	@Transactional
	public Car findCarByLot(int carId, int lotId) {
		return carRepository.findCarByLot(carId, lotId);
	}

}
