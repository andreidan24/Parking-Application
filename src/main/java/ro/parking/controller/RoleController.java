package ro.parking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import ro.parking.business.RoleBO;
import ro.parking.controller.util.Response;
import ro.parking.datastructures.Role;

@RestController
public class RoleController {

	@Autowired
	private RoleBO roleBO;

	@RequestMapping(value = "/roles", method = RequestMethod.GET)
	public @ResponseBody Response getRoles() {
		Response response = new Response();

		try {
			List<Role> listOfRoles = roleBO.listAllRoles();

			response.setSuccess(true);
			response.setData(listOfRoles);
		} catch (Exception e) {
		}

		return response;
	}

	@RequestMapping(value = "/roles/{id}", method = RequestMethod.GET)
	public @ResponseBody Response getRoleId(@PathVariable int id) {
		Response response = new Response();

		try {
			Role role = new Role();
			role = roleBO.getRoleById(id);

			response.setSuccess(true);
			response.setData(role);
		} catch (Exception e) {
			response.setSuccess(false);
		}

		return response;
	}
}
