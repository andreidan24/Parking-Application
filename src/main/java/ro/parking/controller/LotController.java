package ro.parking.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import ro.parking.business.LotBO;
import ro.parking.controller.datastructures.LotInput;
import ro.parking.controller.util.Response;
import ro.parking.datastructures.Lot;

@RestController
public class LotController {

	@Autowired
	private LotBO lotBO;

	@RequestMapping(value = "/lots", method = RequestMethod.GET)
	public Response getLots(HttpServletRequest request) {
		Response response = new Response();

		try {

			List<Lot> listOfLots = new ArrayList<>();
			listOfLots = lotBO.listAllLots();
			response.setSuccess(true);
			response.setData(listOfLots);
		} catch (Exception e) {
			response.setSuccess(false);
		}

		return response;
	}

	@RequestMapping(value = "/lots/{id}", method = RequestMethod.GET)
	public Response getLotsById(@PathVariable int id, HttpServletRequest request) {
		Response response = new Response();

		try {

			Lot lot = new Lot();
			lot = lotBO.getLotById(id);

			response.setSuccess(true);
			response.setData(lot);
		} catch (Exception e) {
			response.setSuccess(false);
		}

		return response;
	}

	@RequestMapping(value = "/lots", method = RequestMethod.POST)
	public Response insertUser(@RequestBody LotInput lotInput, HttpServletRequest request) {
		Response response = new Response();

		try {

			lotBO.insertLot(lotInput.getSize(), lotInput.isAvailable());
			response.setSuccess(true);
		} catch (Exception e) {
			response.setSuccess(false);
		}
		return response;
	}

	@RequestMapping(value = "/lots/{id}", method = RequestMethod.PATCH)
	public Response updateCar(@PathVariable("id") int id, @RequestBody LotInput lotInput, HttpServletRequest request) {
		Response response = new Response();

		try {

			lotBO.updateLot(lotInput.getSize(), lotInput.isAvailable());
			response.setSuccess(true);
		} catch (Exception e) {
			response.setSuccess(false);
			response.setMessage(e.getMessage());
		}
		return response;
	}

	@RequestMapping(value = "/lots/{id}", method = RequestMethod.DELETE)
	public Response deleteLot(@PathVariable("id") int id, HttpServletRequest request) {
		Response response = new Response();

		try {

			lotBO.deleteLot(id);
			response.setSuccess(true);
		} catch (Exception e) {
			response.setSuccess(false);
		}

		return response;
	}

}
