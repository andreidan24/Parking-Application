package ro.parking.repository;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;

import org.springframework.stereotype.Repository;

import Util.DAOException;
import ro.parking.datastructures.Car;

@Repository
public class CarRepository implements CarRepositoryInterface {

	@PersistenceContext
	EntityManager em;

	@Override
	public List<Car> listCars() {

		return em.createQuery("FROM Car", Car.class).getResultList();

	}

	@Override
	public int insertCar(Car car) {
		em.persist(car);
		em.flush();
		return car.getCar_id();
	}

	@Override
	public void deleteCar(int carId) throws DAOException {

		Car car = em.find(Car.class, carId);
		if (car != null) {
			em.remove(car);
		} else {
			throw new DAOException("Car with id : " + carId + " not found");
		}
	}

	@Override
	public void updateCar(Car car) throws DAOException {
		int carId = car.getCar_id();

		Car foundCar = em.find(Car.class, carId);
		if (foundCar != null) {
			foundCar.setBrand(car.getBrand());
			foundCar.setColor(car.getColor());
			foundCar.setModel(car.getModel());
			em.merge(foundCar);
		} else {
			throw new DAOException("Car not found [id " + carId + "]");
		}
		em.merge(car);
	}

	@Override
	public Car findCarById(int carId) {

		Car car = em.find(Car.class, carId);
		return car;
	}

	@Override
	public Car findCarByLot(int carId, int lotId) {
		TypedQuery<Car> query = em.createQuery("FROM  Cars c WHERE c.car_id = :carId and c.lots.lot_id = :lotId ",
				Car.class);
		query.setParameter("carId", carId);
		query.setParameter("lotId", lotId);

		return query.getSingleResult();
	}

}
