package ro.parking.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import ro.parking.business.UserBO;
import ro.parking.controller.datastructures.UserInput;
import ro.parking.controller.util.Response;
import ro.parking.datastructures.User;

@RestController
public class UserController {

	@Autowired
	private UserBO userBO;

	@RequestMapping(value = "/users", method = RequestMethod.GET)
	public Response getUsers(HttpServletRequest request) {
		Response response = new Response();

		try {

			List<User> listOfUsers = userBO.listAllUsers();
			response.setSuccess(true);
			response.setData(listOfUsers);
		} catch (Exception e) {
			response.setSuccess(false);
		}

		return response;
	}

	@RequestMapping(value = "/users/{id}", method = RequestMethod.GET)
	public Response getUserById(@PathVariable int id, HttpServletRequest request) {
		Response response = new Response();

		try {

			User user = new User();
			user = userBO.getUserById(id);

			response.setSuccess(true);
			response.setData(user);
		} catch (Exception e) {
			response.setSuccess(false);
		}

		return response;
	}

	@RequestMapping(value = "/users", method = RequestMethod.POST)
	public Response insertUser(@RequestBody UserInput userInput, HttpServletRequest request) {
		Response response = new Response();

		try {

			userBO.insertUser(userInput.getUserName(), userInput.getFirstName(), userInput.getLastName(),
					userInput.getGender(), userInput.getRoleId());
			response.setSuccess(true);
		} catch (Exception e) {
			response.setSuccess(false);
		}

		return response;
	}

	@RequestMapping(value = "/users/{id}", method = RequestMethod.PATCH)
	public Response updateUser(@PathVariable("id") int id, @RequestBody UserInput userInput,
			HttpServletRequest request) {
		Response response = new Response();

		try {

			userBO.updateUser(userInput.getFirstName(), userInput.getLastName(), userInput.getUserName(),
					userInput.getGender(), userInput.getRoleId());
			response.setSuccess(true);
		} catch (Exception e) {
			response.setSuccess(false);
			response.setMessage(e.getMessage());
		}

		return response;
	}

	@RequestMapping(value = "/users/{id}", method = RequestMethod.DELETE)
	public Response deleteUser(@PathVariable("id") int id, HttpServletRequest request) {
		Response response = new Response();

		try {

			userBO.deleteUser(id);
			response.setSuccess(true);
		} catch (Exception e) {
			response.setSuccess(false);
		}

		return response;
	}
}
