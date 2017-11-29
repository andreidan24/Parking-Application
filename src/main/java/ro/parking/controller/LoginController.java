package ro.parking.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import ro.parking.business.LoginBO;
import ro.parking.controller.util.Response;
import ro.parking.datastructures.LoginInfo;
import ro.parking.datastructures.User;
import ro.parking.repository.UserRepository;

@Service
public class LoginController {

	@Autowired
	private LoginBO loginBO;

	@Autowired
	private UserRepository userRepo;

	@RequestMapping(value = "/login", method = RequestMethod.POST)
	public ResponseEntity<Response> login(@RequestBody LoginInfo loginInfo, HttpServletRequest request) {
		Response response = new Response();
		try {

			if (!loginBO.login(loginInfo)) {
				response.setSuccess(false);
				return new ResponseEntity<Response>(response, HttpStatus.UNAUTHORIZED);
			}

			String accessToken = loginBO.generateAccessToken(loginInfo);
			response.setSuccess(true);
			response.setData(accessToken);

			String username = loginInfo.getUserName();
			User user = userRepo.findUserbyUsername(username);
			response.setUser(user);

			return ResponseEntity.ok(response);
		} catch (Exception e) {
			response.setSuccess(false);
			return new ResponseEntity<Response>(response, HttpStatus.UNAUTHORIZED);
		}
	}
}
