package ro.parking.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import ro.parking.business.CarBO;
import ro.parking.controller.datastructures.CarInput;
import ro.parking.controller.util.Response;
import ro.parking.datastructures.Car;

@RestController
public class CarController {

	@Autowired
	private CarBO carBO;

	@RequestMapping(value = "/cars", method = RequestMethod.GET)
	public Response getCars(HttpServletRequest request) {
		Response response = new Response();

		try {

			List<Car> listOfCars = carBO.listAllCars();
			response.setSuccess(true);
			response.setData(listOfCars);
		} catch (Exception e) {
			response.setSuccess(false);
		}

		return response;
	}

	@RequestMapping(value = "/cars/{id}", method = RequestMethod.GET)
	public Response getCarsById(@PathVariable int id, HttpServletRequest request) {
		Response response = new Response();

		try {

			Car car = new Car();
			car = carBO.getCarById(id);

			response.setSuccess(true);
			response.setData(car);
		} catch (Exception e) {
			response.setSuccess(false);
		}

		return response;
	}

	@RequestMapping(value = "/cars", method = RequestMethod.POST)
	public Response insertUser(@RequestBody CarInput carInput, HttpServletRequest request) {
		Response response = new Response();

		try {

			carBO.insertCar(carInput.getUserId(), carInput.getBrand(), carInput.getColor(), carInput.getModel(),
					carInput.getLotId());
			response.setSuccess(true);
		} catch (Exception e) {
			response.setSuccess(false);
		}
		return response;
	}

	@RequestMapping(value = "/cars/{id}", method = RequestMethod.PATCH)
	public Response updateCar(@PathVariable("id") int id, @RequestBody CarInput carInput, HttpServletRequest request) {
		Response response = new Response();

		try {

			carBO.updateCar(carInput.getUserId(), carInput.getBrand(), carInput.getColor(), carInput.getModel(),
					carInput.getLotId());
			response.setSuccess(true);
		} catch (Exception e) {
			response.setSuccess(false);
			response.setMessage(e.getMessage());
		}
		return response;
	}

	@RequestMapping(value = "/cars/{id}", method = RequestMethod.DELETE)
	public Response deleteUser(@PathVariable("id") int id, HttpServletRequest request) {
		Response response = new Response();

		try {

			carBO.deleteCar(id);
			response.setSuccess(true);
		} catch (Exception e) {
			response.setSuccess(false);
		}

		return response;
	}
}
