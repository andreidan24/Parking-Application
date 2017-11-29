package ro.parking.business;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import Util.BOException;
import Util.DAOException;
import ro.parking.datastructures.Role;
import ro.parking.datastructures.User;
import ro.parking.repository.UserRepository;

@Service
public class UserBO {
	@Autowired
	private UserRepository userRepo;

	public UserRepository getUserRepository() {
		return userRepo;
	}

	public void userRepo(UserRepository userRepo) {
		this.userRepo = userRepo;
	}

	@Transactional
	public void insertUser(String userName, String firstName, String lastName, String gender, int roleId)
			throws BOException {
		User user = new User();

		Role role = new Role();
		role.setRole_id(roleId);
		user.setRole(role);
		user.setFirstName(firstName);
		user.setLastName(lastName);
		user.setUserName(userName);
		user.setGender(gender);

		userRepo.insertUser(user);
	}

	@Transactional
	public void deleteUser(int userId) throws DAOException {
		userRepo.deleteUser(userId);
	}

	@Transactional
	public void updateUser(String userName, String firstName, String gender, String lastName, int roleId)
			throws DAOException {
		User user = new User();

		Role role = new Role();
		role.setRole_id(roleId);
		user.setRole(role);
		user.setFirstName(firstName);
		user.setLastName(lastName);
		user.setUserName(userName);
		user.setGender(gender);
		userRepo.updateUser(user);
	}

	@Transactional
	public List<User> listAllUsers() {
		return userRepo.listUsers();
	}

	@Transactional
	public User getUserById(int userId) {
		return userRepo.findUserById(userId);
	}
}
